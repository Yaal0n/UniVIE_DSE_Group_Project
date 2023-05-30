package ms_exchange;

import java.util.Timer;
import java.util.TimerTask;

public class Slot implements Runnable {
	Auction auction;
	ExchangeNetwork networkEndpoint;

	public Slot() {
		super();
		Timer timer = new Timer();
		timer.schedule(new TimerTask() {
			@Override
			public void run() {
				System.out.println("Ich bin hier");
				System.out.println("Program wird nach 2 Stunden beendet");
				System.exit(0); // Programm beenden
			}
		}, 2 * 60 * 60 * 1000);// this.auctions = auctions;
	}

	@Override
	public void run() {
		System.out.println("Slot rennt");

		Timer timer = new Timer();
		timer.schedule(new TimerTask() {
			@Override
			public void run() {
				System.out.println("Program wird nach 2 Stunden beendet");
				System.exit(0); // Programm beenden
			}
		}, 1000);
		System.out.println("Slot schlieﬂt");
	}
}
