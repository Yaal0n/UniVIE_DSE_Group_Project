package ms_exchange;

public class Slot implements Runnable {
	Auction auction;
	ExchangeNetwork networkEndpoint;
	int slotDurationInHours;

	public Slot(int slotDurationInHours) {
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
				auction.close();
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
