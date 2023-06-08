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

public class MsExchange {
	List<Slot> availableSlots = new ArrayList<>();
	Properties properties = new Properties();
	ExchangeNetwork networkHandler = new ExchangeNetwork();
	int slotLenght;
	int slotAmount;
	int maxAmountOfAsksInOneInstance;
	int maxAmountOfBidsInOneInstance;

	ExecutorService executorServiceForRunningSlots;
	ScheduledExecutorService executorServiceForCheckingAmountOfBidsAndAsks;

	public MsExchange() {
		super();
		// this.networkHandler = new ExchangeNetwork();
	}

	public void start() {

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

		maxAmountOfAsksInOneInstance = Integer.parseInt(properties.getProperty("maxAmountOfAsksPerSlot"));
		maxAmountOfBidsInOneInstance = Integer.parseInt(properties.getProperty("maxAmountOfBidsPerSlot"));

		executorServiceForRunningSlots = Executors.newFixedThreadPool(slotAmount);

		System.out.println("slotLenght: " + slotLenght);
		System.out.println("slotAmount" + slotAmount);
		System.out.println("maxAmountOfAsksInOneInstance" + maxAmountOfAsksInOneInstance);
		System.out.println("maxAmountOfBidsInOneInstance" + maxAmountOfBidsInOneInstance);

		initializeNewSlots();

		System.out.println("SlotSize: " + availableSlots.size());

		for (int i = 0; i < availableSlots.size(); ++i)
			executorServiceForRunningSlots.execute(availableSlots.get(i));
		System.out.println("MSExchnage fertig");

		checkAmountOfBidsAndAsks();

		executorServiceForRunningSlots.shutdown();

		// Warten Sie, bis alle Slots beendet sind
		while (!executorServiceForRunningSlots.isTerminated()) {
			// Warten Sie auf die Beendigung aller Slots
			// System.out.println("Warten...");
		}

		stopCheckingAmountOfBidsAndAsks();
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
				StartNewMSInstance.startNewInstance();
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
