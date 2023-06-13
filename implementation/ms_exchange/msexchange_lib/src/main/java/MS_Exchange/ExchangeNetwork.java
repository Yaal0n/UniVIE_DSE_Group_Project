package ms_exchange;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cf.Callback;
import cf.CommunicationFramework;
import cf.IProcessRequest;
import cf.InstanceType;
import cf.MSExchangeMethods;
import cf.MSProsumerMethods;
import cf.ParameterObject;
import cf.RecieverBroker;
import cf.RequestMessage;
import cf.SenderBroker;

import main.EOffer;
import main.ProsumerOffer;
import main.Transaction;

import ms_exchange.errorHandling.EOfferTypeIsWrongCheckedException;

public class ExchangeNetwork implements IProcessRequest {
	String ipAdress = "localhost";
	int port;
	int portForSender;
	int maxAmountOfAsksInOneInstance;
	int maxAmountOfBidsInOneInstance;
	// List<Transaction> storedTransactions = new ArrayList<>();
	List<Auction> auctions = new ArrayList<>();
	int auctionCounterForBids = 0;
	int auctionCounterForAsks = 0;
	boolean isNewInstanceCreated = false;
	CommunicationFramework<?> cf = CommunicationFramework.getInstance();
	String instanceID;

	// FOR SENDING
	SenderBroker senderBroker;

	public ExchangeNetwork(int port, int portForSender) {
		super();
		this.port = port;
		this.portForSender = portForSender;

		// Receiver Broker
		RecieverBroker<?> recieverBroker = cf.createRecieverBroker(port, "localhost", "Exchange1",
				InstanceType.MSExchange);
		IProcessRequest<Float, Float, String, String> remoteObject = this;
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();

		// Sender Broker
		instanceID = String.valueOf(port); // Port ist f�r jede Instanz eindeutig -> also brauche ich keine extra ID
											// mehr
		senderBroker = cf.createSenderBroker(portForSender, "localhost", instanceID, InstanceType.MSExchange);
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
		System.out.println("auctionsSize: " + auctions.size());
	}

	public synchronized boolean getOfferFromProsumer(ProsumerOffer prosumerOffer)
			throws EOfferTypeIsWrongCheckedException {

		if (CheckProsumerBidsAndAsks.getAsks() >= maxAmountOfAsksInOneInstance
				|| CheckProsumerBidsAndAsks.getBids() >= maxAmountOfBidsInOneInstance) {
			System.out.println("Maximum erreicht!!");

			if (!isNewInstanceCreated) {
				NewMsInstance.startNewInstance(port + 1, portForSender + 1);
				isNewInstanceCreated = true;
				System.out.println("StartNewInstance Executed...");
			}
			return false;
		}

		if (isNewInstanceCreated) {

		}

		Auction auction = getNextAvailableAuction(prosumerOffer.getOfferType());
		if (auction != null) {
			auction.storeNewBidOrAsk(prosumerOffer);
			System.out.println("Stored!");
			return true;
		}
		return false;
	}

	public void setNewInstanceCreated(boolean isNewInstanceCreated) {
		this.isNewInstanceCreated = isNewInstanceCreated;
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

	public synchronized void forwardingProsumerOfferToNextExchange() {
		ProsumerOffer p = new ProsumerOffer("a", 32.34f, 4300.0f, EOffer.Bid);
		ParameterObject<ProsumerOffer, Float, String> params = new ParameterObject<ProsumerOffer, Float, String>(p,
				3.15f, "");
		// ParameterObject<Float, Float, String> params2 = new ParameterObject<Float,
		// Float, String>(3.15f, 3.15f, "");
		RequestMessage request = new RequestMessage(params, InstanceType.MSExchange);

		request.setMethodName(MSExchangeMethods.forwardingProsumerOfferToNextExchange);

		Callback callback = new CallbackObject();
		System.out.println("Send with port: " + portForSender);
		System.out.println("MS port: " + port);

		while (!senderBroker.checkIfInstanceTypeIsOnline(InstanceType.MSExchange)) {
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		senderBroker.send(request, callback);
	}

	public synchronized void sendSuccessfulExecutedTransactionToProsumer(Set<Transaction> transactions) {
		logger.info("transactions to Prosumer: " + transactions);
		ParameterObject<Set<Transaction>, Float, String> params = new ParameterObject<Set<Transaction>, Float, String>(
				transactions, 3.15f, "");
		RequestMessage request = new RequestMessage(params, InstanceType.MSProsumer);

		request.setMethodName(MSProsumerMethods.receiveTransaction);

		Callback callback = new CallbackObject();
		logger.debug("Send with port: " + portForSender);
		logger.debug("MS port: " + port);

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
	public Object process(RequestMessage request) {
		if (request.getMethodNameExchanged() == MSExchangeMethods.forwardingProsumerOfferToNextExchange) {
			System.out.println("RESULT exchange: " + request.getParameterObject().getParam1());
		}

		if (request.getMethodNameExchanged() == MSExchangeMethods.bidsAndAsks) {
			System.out.println("RESULT prosumer: " + request.getParameterObject().getParam1());

			// TEST
			// sendSuccessfulExecutedTransactionToProsumer(new HashSet<Transaction>());

			try {
				getOfferFromProsumer((ProsumerOffer) request.getParameterObject().getParam1());
			} catch (EOfferTypeIsWrongCheckedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
		// request.getMethodNameExchanged();

		// System.out.println(request.getParameterObject().getParam1());
		return new String();
	}
}
