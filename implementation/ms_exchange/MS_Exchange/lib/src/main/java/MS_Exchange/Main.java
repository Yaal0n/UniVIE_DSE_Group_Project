package ms_exchange;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

	Properties properties;
	List<MsExchange> exchangeInstances;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExecutorService executorService = Executors.newFixedThreadPool(3);

		Timer timer = new Timer();
		timer.scheduleAtFixedRate(new TimerTask() {
			@Override
			public void run() {
				System.out.println("Neue Slots");
				for (int i = 0; i < 3; ++i) {
					// new Thread(new Slot()).run();
					Slot s = new Slot();
					executorService.execute(s);
				}
			}
		}, 0, 2000);
		try {
			Thread.sleep(1000000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Properties properties = new Properties();

		try {
			FileInputStream input = new FileInputStream("config.properties");
			properties.load(input);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String slotLenght = properties.getProperty("lenghtOfSlot");
		// String slotLenght = properties.getProperty("lenghtOfSlot");

		// int slotLenght = Integer.parseInt(SlotLenght);
		List<Slot> slots = new ArrayList<>();
		for (int i = 0; i < 3; ++i) {
			Slot slot = new Slot();
			slots.add(slot);
		}
		Runnable newInstance = new MsExchange(slots);
		while (true) {
			System.out.println("Create new Slots");
			newInstance.run();
			System.exit(0);
		}
	}
}
