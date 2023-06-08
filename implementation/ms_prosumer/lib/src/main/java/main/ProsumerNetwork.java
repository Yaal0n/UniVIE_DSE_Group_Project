package main;

import cf.CommunicationFramework;
import cf.IProcessRequest;
import cf.InstanceType;
import cf.MSExchangeRemoteObject;
import cf.MSForeCastProxy;
import cf.RecieverBroker;
import cf.SenderBroker;

public class ProsumerNetwork {
	private String prosumerId;
    private String ipAddress;
    private int portNumber;
    private SenderBroker senderBroker;
    private RecieverBroker<?> recieverBroker;
    
    public ProsumerNetwork(String prosumerId, String ipAddress, int portNumber) {
    	this.prosumerId = prosumerId;
        this.ipAddress = ipAddress;
        this.portNumber = portNumber;

//        CommunicationFramework<?> cf = CommunicationFramework.getInstance();
//        
//        // Create SenderBroker for this ProsumerNetwork
//        senderBroker = cf.createSenderBroker("MSA", portNumber, ipAddress, InstanceType.MSExchange);
//        senderBroker.startRequestor();
//        
//        // Create RecieverBroker for this ProsumerNetwork
//        recieverBroker = cf.createRecieverBroker(portNumber, ipAddress, InstanceType.MSExchange);
//        IProcessRequest<Integer, String, Boolean, String> remoteObject = new MSExchangeRemoteObject();
//        recieverBroker.registerRemoteObject(remoteObject);
//        recieverBroker.startListening();
    }
    
    public float getForecast() {
        MSForeCastProxy proxy = senderBroker.createForeCastProxy();
        // Use the proxy to get the forecast...

        return 0;
    }
    
    public ProsumerOffer sendOfferToExchange(float volume, float price, EOffer type) {
        // Use the SenderBroker to send the offer...

        return new ProsumerOffer(this.prosumerId, volume, price, type);
    }
    
    // Add other methods for interacting with the microservices here...
}
