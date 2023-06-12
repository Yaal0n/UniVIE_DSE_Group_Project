package main;

import java.util.List;

import cf.CommunicationFramework;
import cf.IProcessRequest;
import cf.InstanceType;
import cf.MSExchangeMethods;
import cf.MSExchangeRemoteObject;
import cf.MSProsumerMethods;
import cf.RecieverBroker;
import cf.RequestMessage;
import cf.SenderBroker;
import cf.ParameterObject;
import cf.Callback;

import java.util.HashSet;
import java.util.Set;

public class ProsumerNetwork implements IProcessRequest {
	private String prosumerId;
    private String ipAddress;
    private int sendPortNumber;
    private int receivePortNumber;
    private SenderBroker senderBroker;
    private RecieverBroker<?> recieverBroker;
    private Set<Transaction> transactions;
    
    public ProsumerNetwork(String prosumerId, String ipAddress, int sendPortNumber, int receivePortNumber) {
    	this.prosumerId = prosumerId;
        this.ipAddress = ipAddress;
        this.sendPortNumber = sendPortNumber;
        this.receivePortNumber = receivePortNumber;
        this.transactions = new HashSet<Transaction>();

        CommunicationFramework<?> cf = CommunicationFramework.getInstance();
        String instanceID = prosumerId;

        //FOR SENDING (ports 7100 - ...)
        System.out.println(sendPortNumber + " Start send");
        this.senderBroker = cf.createSenderBroker(this.sendPortNumber, "localhost", instanceID, InstanceType.MSProsumer);
        this.senderBroker.startRequestor();


        //FOR RECIEVING (ports 6000 - 6100)
        System.out.println(receivePortNumber + " Start receive");
        RecieverBroker<?> recieverBroker = cf.createRecieverBroker(this.receivePortNumber, "localhost", instanceID, InstanceType.MSProsumer);
        IProcessRequest<Float, Float, String, String> remoteObject = this;
        recieverBroker.registerRemoteObject(remoteObject);
        recieverBroker.startListening();
    }
    
//    public void getForecast() {
//        MSForeCastProxy proxy = senderBroker.createForeCastProxy();
//        // Use the proxy to get the forecast...
//
//    }
    
    // ProsumerOffer -> void
    public void sendOfferToExchange(float volume, float price, EOffer type) {
        // Use the SenderBroker to send the offer...
    	ParameterObject<ProsumerOffer,Float,String> params = new ParameterObject(new ProsumerOffer(this.prosumerId, volume, price, type), 0, 0);
//    	ParameterObject<ProsumerOffer,Float,String> params = new ParameterObject(new User("aaa", 12),2.3,"Test");
    	RequestMessage request = new RequestMessage(params, InstanceType.MSExchange); // Inst -> ZielType
    	MSExchangeMethods methodName = MSExchangeMethods.bidsAndAsks;
        request.setMethodName(methodName);
        Callback callback = new CallbackObject();
        
        // check ms existence
        
        System.out.println("MSExchange check");
        while(!senderBroker.checkIfInstanceTypeIsOnline(InstanceType.MSExchange)) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("MSExchange is online");
        this.senderBroker.send(request, callback);
    	
        // return new ProsumerOffer(this.prosumerId, volume, price, type);
    }

    
    // Request von Kili mit Trans
	@Override
	public Object process(RequestMessage request) {
		request.getMethodNameProsumer(); //Receive transactions von Kili
		Set<Transaction> receivedTransactions = null;
		if(request.getMethodNameProsumer() == MSProsumerMethods.receiveTransaction) {
			receivedTransactions = (HashSet<Transaction>) request.getParameterObject().getParam1(); // list an transactions
			if (receivedTransactions != null) {
				for (Transaction transaction : receivedTransactions) {
					System.out.println(transaction.toString());
					// this.transactions.add(transaction);
				}
			}
		} 
//		else if(request.getMethodNameProsumer() == MSProsumerMethods.receiveForecast) {
//			ForecastObject forecast = new ForecastObject(request.getParameterObject().getParam1());
//			if (forecast.instanceId == this.prosumerId) {
//				// my Forecast
//			}
//		}
		return 0;
	}
    
    // Add other methods for interacting with the microservices here...
}
