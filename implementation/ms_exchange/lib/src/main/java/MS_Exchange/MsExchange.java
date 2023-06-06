package ms_exchange;

import java.util.ArrayList;
import java.util.List;

public class MsExchange {
	List<Slot> availableSlots = new ArrayList<>();
	int slotsAmount;
	int slotDurationInHours = 3;

	public MsExchange(int slotsAmount) {
		super();
		this.slotsAmount = slotsAmount;
		for (int i = 0; i < slotsAmount; ++i) {
			Slot newSlot = new Slot(i, slotDurationInHours);
			availableSlots.add(newSlot);
		}
	}

	public void start() {
		System.out.println("jsdjf");
		System.out.println("SlotSize: " + availableSlots.size());
		for (int i = 0; i < availableSlots.size(); ++i)
			availableSlots.get(i).run();
		System.out.println("MSExchnage fertig");
	}
}
