package ms_exchange.network;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cf.CommunicationFramework;
import messageData.EOffer;
import messageData.ProsumerOffer;
import messageData.Transaction;
import messages.RequestMessage;
import methodTypes.MSExchangeMethods;
import methodTypes.MSProsumerMethods;
import models.InstanceType;
import models.ParameterObject;
import ms_exchange.errorHandling.EOfferTypeIsWrongCheckedException;
import ms_exchange.logic.Auction;
import ms_exchange.logic.CheckProsumerBidsAndAsks;
import ms_exchange.logic.NewMsInstance;
import reciever.IProcessRequest;
import reciever.RecieverBroker;
import sender.Callback;
import sender.SenderBroker;

public class ExchangeNetwork implements IProcessRequest<String> {
	private int port;
	private int portForSender;
	private int maxAmountOfAsksInOneInstance;
	private int maxAmountOfBidsInOneInstance;
	private List<Auction> auctions = new ArrayList<>();
	private int auctionCounterForBids = 0;
	private int auctionCounterForAsks = 0;
	private boolean allowedToCreateNewInstance = true;
	private CommunicationFramework cf = CommunicationFramework.getInstance();
	private String instanceID;

	// FOR SENDING
	SenderBroker senderBroker;

	public ExchangeNetwork(int port, int portForSender) {
		super();
		this.port = port;
		this.portForSender = portForSender;

		// Receiver Broker
		instanceID = String.valueOf(port); // -> Fungiert auch als ID

		RecieverBroker recieverBroker = cf.createRecieverBroker(port, "10.101.101.17", instanceID,
				InstanceType.MSExchange);
		IProcessRequest<String> remoteObject = this;
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();

		// Sender Broker
		senderBroker = cf.createSenderBroker(portForSender, "10.101.101.17", instanceID, InstanceType.MSExchange);
		senderBroker.startRequestor();
	}

	private static Logger logger = LoggerFactory.getLogger(ExchangeNetwork.class);

	public synchronized void setMaxAmountOfAsksInOneInstance(int maxAmountOfAsksInOneInstance) {
		this.maxAmountOfAsksInOneInstance = maxAmountOfAsksInOneInstance;
	}

	public synchronized void setMaxAmountOfBidsInOneInstance(int maxAmountOfBidsInOneInstance) {
		this.maxAmountOfBidsInOneInstance = maxAmountOfBidsInOneInstance;
	}

	public synchronized void setAuction(Auction auction) {
		auctions.add(auction);
		logger.debug("AuctionsSize: " + auctions.size());
	}

	public void setAllowedToCreateNewInstance(boolean allowedToCreateNewInstance) {
		this.allowedToCreateNewInstance = allowedToCreateNewInstance;
	}

	private synchronized boolean getOfferFromProsumer(ProsumerOffer prosumerOffer)
			throws EOfferTypeIsWrongCheckedException {

		if (CheckProsumerBidsAndAsks.getAsks() > maxAmountOfAsksInOneInstance
				|| CheckProsumerBidsAndAsks.getBids() > maxAmountOfBidsInOneInstance) {
			logger.warn("More bids or asks than allowed!");
			return false;
		}

		if (CheckProsumerBidsAndAsks.getAsks() == maxAmountOfAsksInOneInstance
				|| CheckProsumerBidsAndAsks.getBids() == maxAmountOfBidsInOneInstance) {
			System.out.println(port + ": Maximum reached!!");

			if (allowedToCreateNewInstance) {
				NewMsInstance.startNewInstance(port + 1, portForSender + 1);
				allowedToCreateNewInstance = false;
				logger.info("StartNewInstance Executed...");
			}
			return false;
		}
		System.out.println(port + ": Get from Prosumer");
		Auction auction = getNextAvailableAuction(prosumerOffer.getOfferType());
		if (auction != null) {
			auction.storeNewBidOrAsk(prosumerOffer);
			System.out.println(port + ": Stored!");
			return true;
		}
		return false;
	}

	private Auction getNextAvailableAuction(EOffer offerType) { // um die Bids und Asks gleichm‰ﬂig in den Slots zu
																// verteilen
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

	public synchronized void sendSuccessfulExecutedTransactionToProsumer(Set<Transaction> transactions) {
		logger.info("Transactions to Prosumer: " + transactions);
		ParameterObject<Set<Transaction>, Float, String> params = new ParameterObject<Set<Transaction>, Float, String>(
				transactions, 3.15f, "");
		RequestMessage request = new RequestMessage(params, InstanceType.MSProsumer);

		request.setMethodName(MSProsumerMethods.receiveTransaction);

		Callback callback = new CallbackObject();
		logger.debug("Send with port: " + portForSender);
		logger.debug("MS port: " + port);
		System.out.println(port + ": Send to Prosumer");
		while (!senderBroker.checkIfInstanceTypeIsOnline(InstanceType.MSProsumer)) {
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		logger.info("Send Transaction to Prosumer");
		senderBroker.send(request, callback);
	}

	@Override
	public String process(RequestMessage request) {
		if (request.getMethodNameExchanged() == MSExchangeMethods.bidsAndAsks) {
			logger.info("RESULT from Prosumer: " + request.getParameterObject().getParam1());
			try {
				getOfferFromProsumer((ProsumerOffer) request.getParameterObject().getParam1());
			} catch (EOfferTypeIsWrongCheckedException e) {
				e.printStackTrace();
			}
		}
		return new String("Success");
	}
}
