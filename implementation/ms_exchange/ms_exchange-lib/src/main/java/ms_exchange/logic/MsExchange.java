package ms_exchange.logic;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ms_exchange.network.ExchangeNetwork;

public class MsExchange {
	private List<Slot> availableSlots = new ArrayList<>();
	private Properties properties = new Properties();
	private int port;
	private int portForSender;
	private ExchangeNetwork networkHandler;
	private int slotLenght;
	private int slotAmount;
	private int maxAmountOfAsksPerSlot;
	private int maxAmountOfBidsPerSlot;

	private ExecutorService executorServiceForRunningSlots;

	private static Logger logger = LoggerFactory.getLogger(MsExchange.class);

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

		logger.info("Port: " + port);

		if (portForSender == 0) {
			portForSender = Integer.parseInt(properties.getProperty("portForSender"));
		}

		logger.info("PortForSender: " + portForSender);

		networkHandler = new ExchangeNetwork(port, portForSender);

		while (true) {
			System.out.println("---------------New Slot start------------");
			setTime();
			// System.out.println("Port: " + port);
			maxAmountOfAsksPerSlot = Integer.parseInt(properties.getProperty("maxAmountOfAsksPerSlot"));
			maxAmountOfBidsPerSlot = Integer.parseInt(properties.getProperty("maxAmountOfBidsPerSlot"));

			networkHandler.setMaxAmountOfAsksInOneInstance(maxAmountOfAsksPerSlot * slotAmount);
			networkHandler.setMaxAmountOfBidsInOneInstance(maxAmountOfBidsPerSlot * slotAmount);

			executorServiceForRunningSlots = Executors.newFixedThreadPool(slotAmount);

			logger.info("slotLenght: " + slotLenght);
			logger.info("slotAmount" + slotAmount);
			logger.info("maxAmountOfAsksInOneInstance" + maxAmountOfAsksPerSlot);
			logger.info("maxAmountOfBidsInOneInstance" + maxAmountOfBidsPerSlot);

			initializeNewSlots();

			logger.info("SlotSize: " + availableSlots.size());

			for (int i = 0; i < availableSlots.size(); ++i)
				executorServiceForRunningSlots.execute(availableSlots.get(i));

			executorServiceForRunningSlots.shutdown();

			while (!executorServiceForRunningSlots.isTerminated()) {
				// Wait until Slots are finished
			}
			System.out.println("Habe Fertig!!");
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

	private void setTime() {
		LocalTime currentTime = LocalTime.now();
		logger.info("Current Time: " + currentTime);
		if (currentTime.isAfter(LocalTime.of(8, 0)) && currentTime.isBefore(LocalTime.of(23, 59))) {
			slotLenght = Integer.parseInt(properties.getProperty("lenghtOfSlotAtDay"));
			slotAmount = Integer.parseInt(properties.getProperty("slotsAtDay"));
		} else {
			slotLenght = Integer.parseInt(properties.getProperty("lenghtOfSlotAtDay"));
			slotAmount = Integer.parseInt(properties.getProperty("slotsAtDay"));
		}
	}
}
