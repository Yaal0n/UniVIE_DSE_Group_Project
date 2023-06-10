package ms_exchange;

import java.util.ArrayList;
import java.util.List;

import ms_exchange.errorHandling.EOfferTypeIsWrongCheckedException;

public class ExchangeNetwork {
	String ipAdress = "localhost";
	int portNumber = 4000;
	int maxAmountOfAsksInOneInstance;
	int maxAmountOfBidsInOneInstance;
	// List<Transaction> storedTransactions = new ArrayList<>();
	List<Auction> auctions = new ArrayList<>();
	int auctionCounterForBids = 0;
	int auctionCounterForAsks = 0;
	boolean isFirstTime = false;
	List<Boolean> isSlotEmpty = new ArrayList<>();
	// CommunicationFramework<?> cf = CommunicationFramework.getInstance();
	// MSForeCastProxy proxy;

	public ExchangeNetwork(int port, int maxAmountOfAsksInOneInstance, int maxAmountOfBidsInOneInstance) {
		super();
		this.portNumber = port;
		this.maxAmountOfAsksInOneInstance = maxAmountOfAsksInOneInstance;
		this.maxAmountOfBidsInOneInstance = maxAmountOfBidsInOneInstance;
		System.out.println("auctionCounterForAsks: " + auctionCounterForAsks);
		System.out.println("auctionCounterForBids: " + auctionCounterForBids);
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

	public synchronized void setAuction(Auction auction) {
		auctions.add(auction);
		System.out.println("auctionsSize: " + auctions.size());
	}

	public synchronized boolean getOfferFromProsumer(ProsumerOffer prosumerOffer)
			throws EOfferTypeIsWrongCheckedException {

		if (CheckProsumerBidsAndAsks.getAsks() >= maxAmountOfAsksInOneInstance
				|| CheckProsumerBidsAndAsks.getBids() >= maxAmountOfBidsInOneInstance) {
			System.out.println("Maximum erreicht!!");
			if (!isFirstTime) {
				NewMsInstance.startNewInstance(portNumber + 1);
				isFirstTime = true;
				System.out.println("StartNewInstance Executed...");
			}
			return false;
		}

		Auction auction = getNextAvailableAuction(prosumerOffer.getOfferType());
		if (auction != null) {
			auction.storeNewBidOrAsk(prosumerOffer);
			System.out.println("Stored!");
			return true;
		}
		return true;
	}

	private Auction getNextAvailableAuction(EOffer offerType) {
		int auctionCounter;
		if (offerType == EOffer.Bid) {
			auctionCounter = auctionCounterForBids;
			auctionCounterForBids = (++auctionCounterForBids) % auctions.size();
		} else {
			auctionCounter = auctionCounterForAsks;
			auctionCounterForAsks = (++auctionCounterForAsks) % auctions.size();
		}

		for (int i = 0; i < auctions.size(); i++) {
			Auction auction = auctions.get((auctionCounter + 1) % auctions.size());
			if (!auction.isAuctionFull()) {
				return auction;
			}
		}
		return null;
	}

	public void setIsSlotEmpty() {
		isSlotEmpty.add(true);
	}

	public List<Boolean> isSlotEmpty() {
		return isSlotEmpty;
	}

	public synchronized void sendSuccessfulExecutedTransactionToProsumer(List<Transaction> transactions) {
		CallbackObjectSendSuccessfulExecutedTransactionToProsumer callback = new CallbackObjectSendSuccessfulExecutedTransactionToProsumer();
		// proxy.asynch_getCounter(callback, transactions, "MethodNameFromProsumer");
	}
	/*
	 * public List<Transaction> storeSuccessfulExecutedTransactionForProsumer() {
	 * return storedTransactions; }
	 */
}
