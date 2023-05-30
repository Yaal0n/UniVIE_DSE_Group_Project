package ms_exchange;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class MsExchange implements Runnable {
	List<Slot> availableSlots = new ArrayList<>();
	int slotDurationInHours = 3;

	public MsExchange(List<Slot> slots) {
		super();
		this.availableSlots = slots;
	}

	@Override
	public void run() {
		Timer timer = new Timer();
		timer.scheduleAtFixedRate(new TimerTask() {
			@Override
			public void run() {
				System.out.println("SlotSize: " + availableSlots.size());
				for (int i = 0; i < availableSlots.size(); ++i)
					availableSlots.get(i).run();
			}
		}, 0, 60);
	}
}
