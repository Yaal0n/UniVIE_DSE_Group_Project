package prosumer;

import cf.CommunicationFramework;
import consumer.Consumer;
import energyCommunity.EnergyCommunity;
import messageData.CallbackObject;
import messageData.EOffer;
import messageData.EPredictionType;
import messageData.ProsumerOffer;
import messageData.Transaction;
import methodTypes.MSExchangeMethods;
import methodTypes.MSForecastMethods;
import methodTypes.MSProsumerMethods;
import reciever.IProcessRequest;
import reciever.RecieverBroker;
import models.InstanceType;
import models.ParameterObject;
import producer.Producer;
import sender.Callback;
import sender.SenderBroker;
import storage.StorageManager;
import messages.RequestMessage;


import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ProsumerNetwork implements IProcessRequest {
	private Prosumer prosumer;
    private String ipAddress;
    private int sendPortNumber;
    private int receivePortNumber;
    private SenderBroker senderBroker;
    private RecieverBroker recieverBroker;
    private Set<Transaction> transactions;
    private StorageManager storageManager;
    
    public ProsumerNetwork(String ipAddress, int sendPortNumber, int receivePortNumber) {
        this.ipAddress = ipAddress;
        this.sendPortNumber = sendPortNumber;
        this.receivePortNumber = receivePortNumber;
        this.transactions = new HashSet<Transaction>();
    }
    
    public void setProsumer(Prosumer prosumer) {
    	this.prosumer = prosumer;
    }
    
    public void setStorageManager(StorageManager storageManager) {
    	this.storageManager = storageManager;
    }
    
    public void setCommunicationFramework() {
    	CommunicationFramework cf = CommunicationFramework.getInstance();
        String instanceID = this.prosumer.getId();

        //FOR SENDING (ports 7100 - ...)
        System.out.println(sendPortNumber + " Start send");
        this.senderBroker = cf.createSenderBroker(this.sendPortNumber, this.ipAddress, instanceID, InstanceType.MSProsumer);
        this.senderBroker.startRequestor();


        //FOR RECIEVING (ports 6000 - 6100)
        System.out.println(receivePortNumber + " Start receive");
        RecieverBroker recieverBroker = cf.createRecieverBroker(this.receivePortNumber, this.ipAddress, instanceID, InstanceType.MSProsumer);
        IProcessRequest<Float> remoteObject = this;
        recieverBroker.registerRemoteObject(remoteObject);
        recieverBroker.startListening();
    }
    
    public void getForecast(EPredictionType type, String consumerOrProsumerId) {
    	ParameterObject<EPredictionType, String,String> params = new ParameterObject(type, consumerOrProsumerId, 0);
    	RequestMessage request = new RequestMessage(params, InstanceType.MSForecast);
    	MSForecastMethods methodName = MSForecastMethods.calculateForeCast;
    	request.setMethodName(methodName);
    	Callback callback = new CallbackObject();
    	
    	while(!senderBroker.checkIfInstanceTypeIsOnline(InstanceType.MSForecast)) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    	
    	this.senderBroker.send(request, callback);
    	System.out.println("Sent to Forecast from Prosumer: " + this.prosumer.getId());
    }
    
    // ProsumerOffer -> void
    public void sendOfferToExchange(float volume, float price, EOffer type) {
        // Use the SenderBroker to send the offer...
    	ProsumerOffer prosumerOffer = new ProsumerOffer(this.prosumer.getId(), price, volume, type);
    	ParameterObject<ProsumerOffer,Float,String> params = new ParameterObject(prosumerOffer, 0, 0);
    	RequestMessage request = new RequestMessage(params, InstanceType.MSExchange); // Inst -> ZielType
    	MSExchangeMethods methodName = MSExchangeMethods.bidsAndAsks;
        request.setMethodName(methodName);
        Callback callback = new CallbackObject();
        
        // check ms existence
        
        // System.out.println("MSExchange check");
        while(!senderBroker.checkIfInstanceTypeIsOnline(InstanceType.MSExchange)) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        // System.out.println("MSExchange is online");
        this.senderBroker.send(request, callback);
    	
        // return new ProsumerOffer(this.prosumerId, volume, price, type);
    }
    
    private void fulfilTransactions() {
        for (Transaction transaction : this.transactions) {
        	
        	// STORAGE
//        	this.storageManager.storeTransaction(transaction); // NEEDS TO BE CHECKED

        	Map<String, EOffer> prosumerOffers = transaction.getProsumerOffers();
            float price = transaction.getPrice();
            float energy = transaction.getEnergy();
            
            String bidProsumerId = null;
            String askProsumerId = null;
            
            for (Map.Entry<String, EOffer> entry : prosumerOffers.entrySet()) {
                if (entry.getValue() == EOffer.Bid) {
                    bidProsumerId = entry.getKey();
                } else if (entry.getValue() == EOffer.Ask) {
                    askProsumerId = entry.getKey();
                }
            }
            
            if (bidProsumerId == null || askProsumerId == null) {
                throw new IllegalStateException("A transaction should have both a bid and an ask");
            }
            
            Prosumer bidProsumer = EnergyCommunity.findProsumerById(bidProsumerId);
            Prosumer askProsumer = EnergyCommunity.findProsumerById(askProsumerId);
            
            bidProsumer.changeBalance(-price); // pay
            bidProsumer.setEnergyAvailable(energy); // Receive the energy
            
            askProsumer.changeBalance(price); // get money
            askProsumer.setEnergyAvailable(-energy); // Give the energy
        }
        
        // Clear the transactions
        transactions.clear();
    }
    
    // Request von Kili mit Trans
	@Override
	public Object process(RequestMessage request) {
		
		//System.out.println("METHOD: " + request.getMethodNameProsumer());
		
		Set<Transaction> receivedTransactions = null;
		if(request.getMethodNameProsumer() == MSProsumerMethods.receiveTransaction) {
			receivedTransactions = (HashSet<Transaction>) request.getParameterObject().getParam1(); // list an transactions
			if (receivedTransactions != null && this.prosumer.getId().equals("family-house1")) { // HOUSE!!!
				for (Transaction transaction : receivedTransactions) {
					
					System.out.println(transaction.toString()); // COMMENT OUT
					this.transactions.add(transaction);
					if (!this.storageManager.getTransactions().contains(transaction)) {
						this.storageManager.storeTransaction(transaction);
					}
				}
				fulfilTransactions();
			}
		} else if(request.getMethodNameProsumer() == MSProsumerMethods.receiveForecast) { 
			
			// 1=energy; 2=ProsumerId; 3=Consumer/Producer Id
			if (request.getParameterObject().getParam2().equals(this.prosumer.getId())) {
				for (Consumer consumer : this.prosumer.getConsumers()) {
					if (request.getParameterObject().getParam3().equals(consumer.getConsumerId())) {
						float energy = (float) request.getParameterObject().getParam1();
						this.prosumer.setEnergyAvailable(-energy);
						System.out.println("Consumer " + consumer.getConsumerId() + " received " + energy + " energy");
					}
				}
				for (Producer producer : this.prosumer.getProducers()) {
					if (request.getParameterObject().getParam3().equals(producer.getProducerId())) {
						float energy = (float) request.getParameterObject().getParam1();
						this.prosumer.setEnergyAvailable(energy);
						System.out.println("Producer " + producer.getProducerId() + " received " + energy + " energy");
					}
				}
			}
		}
		return 0;
	}
}
