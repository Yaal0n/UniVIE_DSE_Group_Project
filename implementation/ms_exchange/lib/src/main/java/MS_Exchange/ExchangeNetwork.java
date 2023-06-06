package ms_exchange;

import cf.CommunicationFramework;
import cf.IProcessRequest;
import cf.InstanceType;
import cf.MSExchangeRemoteObject;
import cf.MSForeCastProxy;
import cf.RecieverBroker;
import cf.SenderBroker;

public class ExchangeNetwork {
	String ipAdress = "localhost";
	int portNumber = 4000;
	CommunicationFramework<?> cf = CommunicationFramework.getInstance();
	MSForeCastProxy proxy;

	public ExchangeNetwork() {
		super();
		// FOR SENDING
		SenderBroker senderBroker = cf.createSenderBroker("MSA", 3500, "localhost", InstanceType.MSExchange);
		senderBroker.startRequestor();
		MSForeCastProxy proxy = senderBroker.createForeCastProxy();

		// FOR RECIEVING
		RecieverBroker<?> recieverBroker = cf.createRecieverBroker(5050, "localhost", InstanceType.MSExchange);
		IProcessRequest<Integer, String, Boolean, String> remoteObject = new MSExchangeRemoteObject();
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();

	}

	public void getOfferFromProsumer(Auction currentAuction) {
		CallbackObjectGetProsumerOffer callback = new CallbackObjectGetProsumerOffer(currentAuction);
		currentAuction.setOfferDelivered(false);
		// proxy.asynch_getCounter(callback, portNumber, ipAdress, false);
	}

	public Transaction sendSuccessfulExecutedTransactionsToProsumer() {
		Transaction sendTransaction = new Transaction();
		return sendTransaction;
	}
}
