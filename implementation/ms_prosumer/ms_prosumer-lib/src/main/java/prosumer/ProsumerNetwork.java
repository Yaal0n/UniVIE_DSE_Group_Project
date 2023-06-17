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

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProsumerNetwork implements IProcessRequest {
	private Prosumer prosumer;
	private Prosumer masterProsumer;
    private String ipAddress;
    private int sendPortNumber;
    private int receivePortNumber;
    private SenderBroker senderBroker;
    private RecieverBroker recieverBroker;
    private Set<Transaction> transactions;
    private StorageManager storageManager;
    private static final Logger LOG = LoggerFactory.getLogger(ProsumerNetwork.class);
    
    public ProsumerNetwork(String ipAddress, int sendPortNumber, int receivePortNumber) {
        this.ipAddress = ipAddress;
        this.sendPortNumber = sendPortNumber;
        this.receivePortNumber = receivePortNumber;
        this.transactions = new HashSet<Transaction>();
    }
    
    public void setProsumer(Prosumer prosumer) {
    	this.prosumer = prosumer;
    }
    
    public void setMasterProsumer(Prosumer masterProsumer) {
    	this.masterProsumer = masterProsumer;
    }
    
    public void setStorageManager(StorageManager storageManager) {
    	this.storageManager = storageManager;
    }
    
    public void setCommunicationFramework() {
    	CommunicationFramework cf = CommunicationFramework.getInstance();
        String instanceID = this.prosumer.getId();

        //FOR SENDING (ports 7100 - ...)
        LOG.info("Port {} can send messages.", this.sendPortNumber);
        this.senderBroker = cf.createSenderBroker(this.sendPortNumber, this.ipAddress, instanceID, InstanceType.MSProsumer);
        this.senderBroker.startRequestor();


        //FOR RECIEVING (ports 6000 - 6100)
        LOG.info("Port {} can receive messages.", this.receivePortNumber);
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
    	
    	// check ms existence
    	while(!senderBroker.checkIfInstanceTypeIsOnline(InstanceType.MSForecast)) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                LOG.error("Error by searching for MS Forecast");
            }
        }
    	
    	this.senderBroker.send(request, callback);
    	LOG.info("Message was sent to MS Forecast from Prosumer with ID {}", this.prosumer.getId());
    }
    
    public void sendOfferToExchange(float volume, float price, EOffer type) {
        // Use the SenderBroker to send the offer...
    	ProsumerOffer prosumerOffer = new ProsumerOffer(this.prosumer.getId(), price, volume, type);
    	ParameterObject<ProsumerOffer,Float,String> params = new ParameterObject(prosumerOffer, 0, 0);
    	RequestMessage request = new RequestMessage(params, InstanceType.MSExchange); // Inst -> ZielType
    	MSExchangeMethods methodName = MSExchangeMethods.bidsAndAsks;
        request.setMethodName(methodName);
        Callback callback = new CallbackObject();
        
        // check ms existence
        while(!senderBroker.checkIfInstanceTypeIsOnline(InstanceType.MSExchange)) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            	LOG.error("Error by searching for MS Exchange");
            }
        }
        
        this.senderBroker.send(request, callback);
    }
    
    // Transfer money/energy
    private void fulfilTransactions() {
        for (Transaction transaction : this.transactions) {
        	Map<String, EOffer> prosumerOffers = transaction.getProsumerOffers();
            float price = transaction.getPrice();
            float energy = transaction.getEnergy();
            
            String bidProsumerId = null;
            String askProsumerId = null;
            
            for (Map.Entry<String, EOffer> entry : prosumerOffers.entrySet()) {
                if (entry.getValue().equals(EOffer.Bid)) {
                    bidProsumerId = entry.getKey();
                } else if (entry.getValue().equals(EOffer.Ask)) {
                    askProsumerId = entry.getKey();
                }
            }
            
            if (bidProsumerId == null || askProsumerId == null) {
                LOG.error("A transaction {} should have both a bid and an ask price", transaction.getTransactionId());
            }
            
            Prosumer bidProsumer = EnergyCommunity.findProsumerById(bidProsumerId);
            Prosumer askProsumer = EnergyCommunity.findProsumerById(askProsumerId);
            
            if (bidProsumer.getBalance() - price > 0) {
	            bidProsumer.changeBalance(-price); // pay
	            bidProsumer.setEnergyAvailable(energy); // Receive the energy
            } else {
            	continue;
            }
            
            if (askProsumer.getEnergyAvailable() - energy > 0) {
	            askProsumer.changeBalance(price); // get money
	            askProsumer.setEnergyAvailable(-energy); // Give the energy
            } else {
            	continue;
            }
        }
        
        // Clear the fulfilled transactions
        transactions.clear();
    }
    
    // Answers from MS Exchange and MS Forecast
	@Override
	public Object process(RequestMessage request) {
		Set<Transaction> receivedTransactions = null;
		if(request.getMethodNameProsumer() == MSProsumerMethods.receiveTransaction) {
			receivedTransactions = (HashSet<Transaction>) request.getParameterObject().getParam1(); // set of transactions
			// Here needs to be one prosumer, that serves like the "master" prosumer and fulfills the transactions
			if (receivedTransactions != null && this.prosumer.getId().equals("family-house1")) { // this.masterProsumer.getId()
				for (Transaction transaction : receivedTransactions) {
					
					LOG.info("Transaction with ID {} was received", transaction.getTransactionId());
					// If transaction is unique
					if (!this.storageManager.getTransactions().contains(transaction)) {
						this.transactions.add(transaction);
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
						if (energy < 0) {
							LOG.error("Cannot get negative energy consumption value {} for consumer {}", energy, consumer.getConsumerId());
						} else {
							this.prosumer.setEnergyAvailable(-energy);
							LOG.info("Consumer with ID {} has consumed {} energy", consumer.getConsumerId(), energy);
						}
					}
				}
				for (Producer producer : this.prosumer.getProducers()) {
					if (request.getParameterObject().getParam3().equals(producer.getProducerId())) {
						float energy = (float) request.getParameterObject().getParam1();
						if (energy < 0) {
							LOG.error("Cannot get negative energy production value {} for producer {}", energy, producer.getProducerId());
						} else {
							this.prosumer.setEnergyAvailable(energy);
							LOG.info("Producer with ID {} has produced {} energy", producer.getProducerId(), energy);
						}
					}
				}
			}
		}
		return 0;
	}
}
