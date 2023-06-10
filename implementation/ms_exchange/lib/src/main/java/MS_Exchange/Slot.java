package ms_exchange;

import java.util.List;

import ms_exchange.errorHandling.NoBreakEvenPointFoundCheckedException;

public class Slot implements Runnable {
	int slotId;
	int slotDurationInHours;
	Auction auction;
	ExchangeNetwork networkHandler;

	public Slot(int slotId, int slotDurationInHours, ExchangeNetwork networkHandler) {
		this.slotDurationInHours = slotDurationInHours;
		auction = new Auction();
		this.networkHandler = networkHandler;
		this.networkHandler.setAuction(auction);
	}

	@Override
	public void run() {
		System.out.println("started Slot...");
		long startTime = System.currentTimeMillis();
		System.out.println(startTime);
		boolean isSlotOpen = true;
		while (isSlotOpen) {
			if (System.currentTimeMillis() - startTime >= 5 * 1000) { // + 3 * 60
				isSlotOpen = false;
				System.out.println("Slot Concluded...");
				try {
					networkHandler.forwardingProsumerOfferToNextExchange();
					// networkHandler.setStoredTransactions(auction.closeTest(asks, bids));
					// networkHandler.sendSuccessfulExecutedTransactionToProsumer(auction.closeTest(asks,
					// bids));
					List<Transaction> transactions = auction.close();
					if (transactions != null && !transactions.isEmpty()) {
						networkHandler.sendSuccessfulExecutedTransactionToProsumer(transactions);
					}
				} catch (NoBreakEvenPointFoundCheckedException e) {
					e.printStackTrace();
				}
			}
		}
	}

	/*
	 * @Override public void run() { System.out.println("Slot rennt"); Timer timer =
	 * new Timer(); timer.scheduleAtFixedRate(new TimerTask() {
	 * 
	 * @Override public void run() {
	 * System.out.println("Program wird nach 2 Stunden beendet");
	 * 
	 * // System.exit(0); // Programm beenden } }, 0, 60 * 60 * 1000);
	 * System.out.println("Slot schliet"); }
	 */
}
