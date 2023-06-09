package ms_exchange;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import ms_exchange.errorHandling.EOfferTypeIsWrongCheckedException;

public class MsExchange {
	List<Slot> availableSlots = new ArrayList<>();
	Properties properties = new Properties();
	int port;
	ExchangeNetwork networkHandler;
	int slotLenght;
	int slotAmount;
	int maxAmountOfAsksPerSlot;
	int maxAmountOfBidsPerSlot;

	ExecutorService executorServiceForRunningSlots;
	ScheduledExecutorService executorServiceForCheckingAmountOfBidsAndAsks;

	public MsExchange(int port) {
		super();
		this.port = port;
		// this.networkHandler = new ExchangeNetwork();
	}

	public void start() {

		String pathToPropertyFile = "/config.properties";

		try {
			InputStream input = getClass().getResourceAsStream("/config.properties");
			properties.load(input);
		} catch (IOException | NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// while (true) {
		LocalTime currentTime = LocalTime.now();
		System.out.println(currentTime);
		if (currentTime.isAfter(LocalTime.of(8, 0)) && currentTime.isBefore(LocalTime.of(23, 59))) {
			slotLenght = Integer.parseInt(properties.getProperty("lenghtOfSlotAtDay"));
		} else {
			slotLenght = Integer.parseInt(properties.getProperty("lenghtOfSlotAtNight"));
		}

		if (currentTime.isAfter(LocalTime.of(8, 0)) && currentTime.isBefore(LocalTime.of(23, 59))) {
			slotAmount = Integer.parseInt(properties.getProperty("slotsAtDay"));
		} else {
			slotAmount = Integer.parseInt(properties.getProperty("slotsAtNight"));
		}

		maxAmountOfAsksPerSlot = Integer.parseInt(properties.getProperty("maxAmountOfAsksPerSlot"));
		maxAmountOfBidsPerSlot = Integer.parseInt(properties.getProperty("maxAmountOfBidsPerSlot"));

		if (port == 0) {
			port = Integer.parseInt(properties.getProperty("port"));
		}

		System.out.println("Port: " + port);
		networkHandler = new ExchangeNetwork(port, maxAmountOfAsksPerSlot * slotAmount,
				maxAmountOfBidsPerSlot * slotAmount);

		executorServiceForRunningSlots = Executors.newFixedThreadPool(slotAmount);

		System.out.println("slotLenght: " + slotLenght);
		System.out.println("slotAmount" + slotAmount);
		System.out.println("maxAmountOfAsksInOneInstance" + maxAmountOfAsksPerSlot);
		System.out.println("maxAmountOfBidsInOneInstance" + maxAmountOfBidsPerSlot);

		initializeNewSlots();

		List<ProsumerOffer> bids = new ArrayList<>();
		List<ProsumerOffer> asks = new ArrayList<>();
		asks.add(new ProsumerOffer("z", 30.34, 5000, EOffer.Ask));
		asks.add(new ProsumerOffer("y", 32.34, 2980, EOffer.Ask));
		asks.add(new ProsumerOffer("x", 31, 4300, EOffer.Ask));
		asks.add(new ProsumerOffer("w", 32.67, 2000, EOffer.Ask));
		asks.add(new ProsumerOffer("v", 29, 3400, EOffer.Ask));
		asks.add(new ProsumerOffer("u", 30, 5400, EOffer.Ask));
		asks.add(new ProsumerOffer("t", 31.89, 2100, EOffer.Ask));
		asks.add(new ProsumerOffer("s", 29.9, 3300, EOffer.Ask));
		asks.add(new ProsumerOffer("n", 36, 3450, EOffer.Ask));
		asks.add(new ProsumerOffer("m", 33.33, 3400, EOffer.Ask));
		asks.add(new ProsumerOffer("q", 34, 3400, EOffer.Ask));

		bids.add(new ProsumerOffer("a", 32.34, 4300, EOffer.Bid));
		bids.add(new ProsumerOffer("b", 33, 6000, EOffer.Bid));
		bids.add(new ProsumerOffer("c", 32.34, 2900, EOffer.Bid));
		bids.add(new ProsumerOffer("d", 31, 4000, EOffer.Bid));
		bids.add(new ProsumerOffer("e", 31, 4000, EOffer.Bid));
		bids.add(new ProsumerOffer("f", 31, 4000, EOffer.Bid));
		bids.add(new ProsumerOffer("g", 31, 4000, EOffer.Bid));
		bids.add(new ProsumerOffer("h", 31, 4000, EOffer.Bid));
		bids.add(new ProsumerOffer("i", 31, 4000, EOffer.Bid));
		bids.add(new ProsumerOffer("j", 31, 4000, EOffer.Bid));
		bids.add(new ProsumerOffer("k", 31, 4000, EOffer.Bid));
		bids.add(new ProsumerOffer("l", 31, 4000, EOffer.Bid));

		try {
			networkHandler.getOfferFromProsumer(bids.get(0));
			networkHandler.getOfferFromProsumer(bids.get(1));
			networkHandler.getOfferFromProsumer(bids.get(2));
			networkHandler.getOfferFromProsumer(bids.get(3));
			networkHandler.getOfferFromProsumer(bids.get(4));
			networkHandler.getOfferFromProsumer(bids.get(5));
			networkHandler.getOfferFromProsumer(bids.get(6));
			networkHandler.getOfferFromProsumer(bids.get(7));
			networkHandler.getOfferFromProsumer(bids.get(8));
			networkHandler.getOfferFromProsumer(bids.get(9));
			networkHandler.getOfferFromProsumer(bids.get(10));
			networkHandler.getOfferFromProsumer(bids.get(11));

			networkHandler.getOfferFromProsumer(asks.get(0));
			networkHandler.getOfferFromProsumer(asks.get(1));
			networkHandler.getOfferFromProsumer(asks.get(2));
			networkHandler.getOfferFromProsumer(asks.get(3));
			networkHandler.getOfferFromProsumer(asks.get(4));
			networkHandler.getOfferFromProsumer(asks.get(5));
			networkHandler.getOfferFromProsumer(asks.get(6));
			networkHandler.getOfferFromProsumer(asks.get(7));
			networkHandler.getOfferFromProsumer(asks.get(8));
			networkHandler.getOfferFromProsumer(asks.get(9));
			networkHandler.getOfferFromProsumer(asks.get(10));

		} catch (EOfferTypeIsWrongCheckedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("SlotSize: " + availableSlots.size());

		for (int i = 0; i < availableSlots.size(); ++i)
			executorServiceForRunningSlots.execute(availableSlots.get(i));
		System.out.println("MSExchnage fertig");

		// checkAmountOfBidsAndAsks();

		executorServiceForRunningSlots.shutdown();

		// Warten Sie, bis alle Slots beendet sind
		while (!executorServiceForRunningSlots.isTerminated()) {
			// Warten Sie auf die Beendigung aller Slots
			// System.out.println("Warten...");
		}
		if (CheckIfInstanceHasToTerminate.checkifSlotsWereEmpty(networkHandler.isSlotEmpty()) && port != 5000) {
			NewMsInstance.terminateInstance();
		}
		// stopCheckingAmountOfBidsAndAsks();
		// }
	}

	private void initializeNewSlots() {
		for (int i = 0; i < slotAmount; ++i) {
			Slot newSlot = new Slot(i, slotLenght, networkHandler);
			availableSlots.add(newSlot);
		}
	}

	private void checkAmountOfBidsAndAsks() {
		executorServiceForCheckingAmountOfBidsAndAsks = Executors.newSingleThreadScheduledExecutor();

		// Definieren des Runnable, das den Check durchführt
		Runnable checkAmountOfBidsAndAsks = () -> {
			if (CheckProsumerBidsAndAsks.getAsks() >= 30 || CheckProsumerBidsAndAsks.getAsks() >= 30) {
				// StartNewMSInstance.startNewInstance();
				executorServiceForCheckingAmountOfBidsAndAsks.shutdown();
			}
		};

		// Schedule das Runnable für periodische Ausführung
		executorServiceForCheckingAmountOfBidsAndAsks.scheduleAtFixedRate(checkAmountOfBidsAndAsks, 0, 1,
				TimeUnit.MINUTES);
	}

	public void stopCheckingAmountOfBidsAndAsks() {
		if (executorServiceForCheckingAmountOfBidsAndAsks != null
				&& !executorServiceForCheckingAmountOfBidsAndAsks.isShutdown()) {
			executorServiceForCheckingAmountOfBidsAndAsks.shutdown(); // Hintergrund-Thread beenden
			try {
				// Warten, bis der Hintergrund-Thread beendet ist (optional)
				executorServiceForCheckingAmountOfBidsAndAsks.awaitTermination(5, TimeUnit.SECONDS);
			} catch (InterruptedException e) {
				// Behandlung von Unterbrechungen
				Thread.currentThread().interrupt();
			}
		}
	}

}
