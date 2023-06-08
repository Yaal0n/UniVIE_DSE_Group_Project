package ms_exchange;

import java.util.ArrayList;
import java.util.List;

import ms_exchange.errorHandling.EOfferTypeIsWrongCheckedException;

public class ExchangeNetwork {
	String ipAdress = "localhost";
	int portNumber = 4000;
	List<Transaction> storedTransactions;
	List<Auction> auctions = new ArrayList<>();
	int auctionCounterForBids = 0;
	int auctionCounterForAsks = 0;
	// CommunicationFramework<?> cf = CommunicationFramework.getInstance();
	// MSForeCastProxy proxy;

	public ExchangeNetwork() {
		super();
		// FOR SENDING
//SenderBroker senderBroker = cf.createSenderBroker("MSA", 3500, "localhost", InstanceType.MSExchange);
//		senderBroker.startRequestor();
//		MSForeCastProxy proxy = senderBroker.createForeCastProxy();

		// FOR RECIEVING
//		RecieverBroker<?> recieverBroker = cf.createRecieverBroker(5050, "localhost", InstanceType.MSExchange);
//		IProcessRequest<Integer, String, Boolean, String> remoteObject = new MSExchangeRemoteObject();
//		recieverBroker.registerRemoteObject(remoteObject);
//		recieverBroker.startListening();
	}

	public List<Transaction> getStoredTransactions() {
		return storedTransactions;
	}

	public void setAuction(Auction auction) {
		auctions.add(auction);
	}

	public void setStoredTransactions(List<Transaction> storedTransactions) {
		this.storedTransactions = storedTransactions;
	}

	public boolean getOfferFromProsumer(ProsumerOffer prosumerOffer) throws EOfferTypeIsWrongCheckedException {

		if (CheckProsumerBidsAndAsks.getAsks() >= 30 || CheckProsumerBidsAndAsks.getBids() >= 30)
			return false;

		if (prosumerOffer.getOfferType() == EOffer.Ask) {
			auctions.get(auctionCounterForAsks).storeNewBidOrAsk(prosumerOffer);
			if (auctionCounterForAsks == auctions.size() - 1)
				auctionCounterForAsks = 0;
			else
				++auctionCounterForAsks;
		} else {
			auctions.get(auctionCounterForBids).storeNewBidOrAsk(prosumerOffer);
			if (auctionCounterForBids == auctions.size() - 1)
				auctionCounterForBids = 0;
			else
				++auctionCounterForBids;
		}
		return true;

	}

	public void sendSuccessfulExecutedTransactionToProsumer(List<Transaction> transactions) {
		CallbackObjectSendSuccessfulExecutedTransactionToProsumer callback = new CallbackObjectSendSuccessfulExecutedTransactionToProsumer();
		// proxy.asynch_getCounter(callback, transactions, "MethodNameFromProsumer");
	}
	/*
	 * public List<Transaction> storeSuccessfulExecutedTransactionForProsumer() {
	 * return storedTransactions; }
	 */
}
