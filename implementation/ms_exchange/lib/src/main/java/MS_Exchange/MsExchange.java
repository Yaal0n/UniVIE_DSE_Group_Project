package ms_exchange;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MsExchange {
	List<Slot> availableSlots = new ArrayList<>();
	Properties properties = new Properties();
	int port;
	int portForSender;
	ExchangeNetwork networkHandler;
	int slotLenght;
	int slotAmount;
	int maxAmountOfAsksPerSlot;
	int maxAmountOfBidsPerSlot;

	ExecutorService executorServiceForRunningSlots;
	// ScheduledExecutorService executorServiceForCheckingAmountOfBidsAndAsks;

	public MsExchange(int port, int portForSender) {
		super();
		this.port = port;
		this.portForSender = portForSender;
	}

	public void start() {

		try {
			InputStream input = getClass().getResourceAsStream("/config.properties");
			properties.load(input);
		} catch (IOException | NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if (port == 0) {
			port = Integer.parseInt(properties.getProperty("port"));
		}

		System.out.println("Port: " + port);

		if (portForSender == 0) {
			portForSender = Integer.parseInt(properties.getProperty("portForSender"));
		}

		networkHandler = new ExchangeNetwork(port, portForSender);

		while (true) {
			LocalTime currentTime = LocalTime.now();
			System.out.println("Current Time: " + currentTime);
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

			networkHandler.setMaxAmountOfAsksInOneInstance(maxAmountOfAsksPerSlot * slotAmount);
			networkHandler.setMaxAmountOfBidsInOneInstance(maxAmountOfBidsPerSlot * slotAmount);

			executorServiceForRunningSlots = Executors.newFixedThreadPool(slotAmount);

			System.out.println("slotLenght: " + slotLenght);
			System.out.println("slotAmount" + slotAmount);
			System.out.println("maxAmountOfAsksInOneInstance" + maxAmountOfAsksPerSlot);
			System.out.println("maxAmountOfBidsInOneInstance" + maxAmountOfBidsPerSlot);

			initializeNewSlots();

			System.out.println("SlotSize: " + availableSlots.size());

			for (int i = 0; i < availableSlots.size(); ++i)
				executorServiceForRunningSlots.execute(availableSlots.get(i));
			System.out.println("MSExchnage fertig");

			executorServiceForRunningSlots.shutdown();

			// Warten Sie, bis alle Slots beendet sind
			while (!executorServiceForRunningSlots.isTerminated()) {
				// Warten Sie auf die Beendigung aller Slots
				// System.out.println("Warten...");
			}

			if (port != 5000)
				NewMsInstance.terminateInstance();
			/*
			 * if (CheckIfInstanceHasToTerminate.checkifSlotsWereEmpty() && port != 5000) {
			 * NewMsInstance.terminateInstance();
			 * networkHandler.setNewInstanceCreated(false); }
			 */
		}
	}

	private void initializeNewSlots() {
		for (int i = 0; i < slotAmount; ++i) {
			Slot newSlot = new Slot(i, slotLenght, networkHandler);
			availableSlots.add(newSlot);
		}
	}
}
