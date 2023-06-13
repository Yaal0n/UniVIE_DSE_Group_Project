package ms_exchange.logic;

import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import main.Transaction;
import ms_exchange.network.ExchangeNetwork;

public class Slot implements Runnable {
	private int slotDurationInHours;
	private Auction auction;
	private ExchangeNetwork networkHandler;

	private static Logger logger = LoggerFactory.getLogger(Slot.class);

	public Slot(int slotId, int slotDurationInHours, ExchangeNetwork networkHandler) {
		this.slotDurationInHours = slotDurationInHours;
		auction = new Auction();
		this.networkHandler = networkHandler;
		this.networkHandler.setAuction(auction);
	}

	@Override
	public void run() {
		logger.info("Started Slot...");
		long startTime = System.currentTimeMillis();
		boolean isSlotOpen = true;
		while (isSlotOpen) {
			// Wait for ProsumerOffer Until Time Ends
			if (System.currentTimeMillis() - startTime >= 5 * 1000) { // + 3 * 60
				isSlotOpen = false;
				logger.info("Slot Concluded...");
				// networkHandler.forwardingProsumerOfferToNextExchange();

				/*
				 * if (auction.isAuctionEmpty()) {
				 * CheckIfInstanceHasToTerminate.setEmptyCounter(); }
				 */
				Set<Transaction> transactions = auction.close();
				if (transactions != null && !transactions.isEmpty()) {
					logger.info("---Sended Treansactions---");
					networkHandler.sendSuccessfulExecutedTransactionToProsumer(transactions);
				}
			}
		}
	}
}
