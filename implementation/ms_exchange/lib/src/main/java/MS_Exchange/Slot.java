package ms_exchange;

import ms_exchange.errorHandling.NoBreakEvenPointFoundCheckedException;

public class Slot implements Runnable {
	int slotId;
	int slotDurationInHours;
	Auction auction;
	ExchangeNetwork networkEndpoint;

	public Slot(int slotId, int slotDurationInHours) {
		this.slotDurationInHours = slotDurationInHours;
		auction = new Auction();
		networkEndpoint = new ExchangeNetwork();
	}

	@Override
	public void run() {
		long startTime = System.currentTimeMillis();
		boolean isSlotOpen = true;
		while (isSlotOpen) {
			if (auction.isOfferDelivered())
				networkEndpoint.getOfferFromProsumer(auction);
			if (System.currentTimeMillis() - startTime >= 60 * 1000) { // + 3 * 60
				isSlotOpen = false;
				try {
					networkEndpoint.setStoredTransactions(auction.close());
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
	 * System.out.println("Slot schlieﬂt"); }
	 */
}
