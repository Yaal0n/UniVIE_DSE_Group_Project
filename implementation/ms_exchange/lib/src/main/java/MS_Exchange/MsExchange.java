package ms_exchange;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MsExchange {
	List<Slot> availableSlots = new ArrayList<>();
	int slotsAmount;
	int slotDurationInHours = 3;
	ExecutorService executorService = Executors.newFixedThreadPool(3);

	public MsExchange(int slotsAmount) {
		super();
		this.slotsAmount = slotsAmount;
		ExchangeNetwork networkHandler = new ExchangeNetwork();
		for (int i = 0; i < slotsAmount; ++i) {
			Slot newSlot = new Slot(i, slotDurationInHours, networkHandler);
			availableSlots.add(newSlot);
		}
	}

	public void start() {
		System.out.println("SlotSize: " + availableSlots.size());
		for (int i = 0; i < availableSlots.size(); ++i)
			executorService.execute(availableSlots.get(i));
		System.out.println("MSExchnage fertig");
		executorService.shutdown();

		// Warten Sie, bis alle Slots beendet sind
		while (!executorService.isTerminated()) {
			// Warten Sie auf die Beendigung aller Slots
			// System.out.println("Warten...");
		}
	}
}
