package ms_exchange;

import java.util.ArrayList;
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
	}

	@Override
	public void run() {
		System.out.println("started Slot...");
		long startTime = System.currentTimeMillis();
		System.out.println(startTime);
		List<ProsumerOffer> bids = new ArrayList<>();
		List<ProsumerOffer> asks = new ArrayList<>();
		asks.add(new ProsumerOffer("a", 30.34, 5000, EOffer.Ask));
		asks.add(new ProsumerOffer("r", 32.34, 2980, EOffer.Ask));
		asks.add(new ProsumerOffer("t", 31, 4300, EOffer.Ask));
		asks.add(new ProsumerOffer("u", 32.67, 2000, EOffer.Ask));
		asks.add(new ProsumerOffer("b", 34, 3400, EOffer.Ask));
		bids.add(new ProsumerOffer("c", 32.34, 4300, EOffer.Bid));
		bids.add(new ProsumerOffer("d", 33, 6000, EOffer.Bid));
		bids.add(new ProsumerOffer("e", 32.34, 2900, EOffer.Bid));
		bids.add(new ProsumerOffer("f", 31, 4000, EOffer.Bid));
		boolean isSlotOpen = true;
		while (isSlotOpen) {
			// if (auction.isOfferDelivered())
			// networkHandler.getOfferFromProsumer(auction);
			// System.out.println(System.currentTimeMillis() - startTime + ": " + 60 *
			// 1000);
			if (System.currentTimeMillis() - startTime >= 5 * 1000) { // + 3 * 60
				isSlotOpen = false;
				System.out.println("Slot Concluded...");
				try {
					networkHandler.setStoredTransactions(auction.closeTest(asks, bids));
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
