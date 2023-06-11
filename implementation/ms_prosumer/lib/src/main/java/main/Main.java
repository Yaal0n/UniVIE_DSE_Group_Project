package main;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
	public static void main(String[] args) {
		List<Prosumer> prosumers = new ArrayList<>();
		try {
			FileReader reader = new FileReader(
					"C:\\Users\\kilia\\git\\DSE_Team_101\\implementation\\ms_prosumer\\lib\\config.properties");
			Properties props = new Properties();
			props.load(reader);

			int i = 1;
			while (props.getProperty("prosumer" + i + ".id") != null) {
				String prosumerId = props.getProperty("prosumer" + i + ".id");
				float energyAvailable = Float.parseFloat(props.getProperty("prosumer" + i + ".energyAvailable"));
				float initialBalance = Float.parseFloat(props.getProperty("prosumer" + i + ".initialBalance"));

<<<<<<< HEAD
				List<Producer> producers = new ArrayList<>();
				int producerCount = Integer.parseInt(props.getProperty("prosumer" + i + ".producer.count"));
				for (int j = 1; j <= producerCount; j++) {
					String producerId = props.getProperty("prosumer" + i + ".producer" + j + ".id");
					EPredictionType type = EPredictionType
							.valueOf(props.getProperty("prosumer" + i + ".producer" + j + ".type"));
					float producingHours = Float
							.parseFloat(props.getProperty("prosumer" + i + ".producer" + j + ".producingHours"));
					producers.add(new Producer(prosumerId, producerId, type, producingHours));
				}

				List<Consumer> consumers = new ArrayList<>();
				int consumerCount = Integer.parseInt(props.getProperty("prosumer" + i + ".consumer.count"));
				for (int j = 1; j <= consumerCount; j++) {
					String consumerId = props.getProperty("prosumer" + i + ".consumer" + j + ".id");
					EPredictionType type = EPredictionType
							.valueOf(props.getProperty("prosumer" + i + ".consumer" + j + ".type"));
					float consumingHours = Float
							.parseFloat(props.getProperty("prosumer" + i + ".consumer" + j + ".consumingHours"));
					consumers.add(new Consumer(prosumerId, consumerId, type, consumingHours));
				}
				String ipAddress = props.getProperty("prosumer" + i + ".ipAddress");
				int portNumber = Integer.parseInt(props.getProperty("prosumer" + i + ".portNumber"));
				ProsumerNetwork prosumerNetwork = new ProsumerNetwork(prosumerId, ipAddress, portNumber);

				Prosumer prosumer = new Prosumer(prosumerId, energyAvailable, initialBalance, producers, consumers,
						prosumerNetwork);
=======
                List<Consumer> consumers = new ArrayList<>();
                int consumerCount = Integer.parseInt(props.getProperty("prosumer" + i + ".consumer.count"));
                for (int j = 1; j <= consumerCount; j++) {
                    String consumerId = props.getProperty("prosumer" + i + ".consumer" + j + ".id");
                    EPredictionType type = EPredictionType.valueOf(props.getProperty("prosumer" + i + ".consumer" + j + ".type"));
                    float consumingHours = Float.parseFloat(props.getProperty("prosumer" + i + ".consumer" + j + ".consumingHours"));
                    consumers.add(new Consumer(prosumerId, consumerId, type, consumingHours));
                }
                String ipAddress = props.getProperty("prosumer" + i + ".ipAddress");
                int sendPortNumber = Integer.parseInt(props.getProperty("prosumer" + i + ".sendPortNumber"));
                int recievePortNumber = Integer.parseInt(props.getProperty("prosumer" + i + ".recievePortNumber"));
                ProsumerNetwork prosumerNetwork = new ProsumerNetwork(prosumerId, ipAddress, sendPortNumber, recievePortNumber);
>>>>>>> 53b986d93ceab05d920eb7dbe626f24d5d38a447

//                Thread prosumerThread = new Thread(() -> {
//                    // each Prosumer should execute
//                    prosumer.balanceEnergy(100);
//                });
//                prosumerThread.start();

				prosumers.add(prosumer);
				i++;
			}
		} catch (IOException ex) {
			ex.printStackTrace();
		}
		System.out.println("Setting are read!");
		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(prosumers.size());

<<<<<<< HEAD
		for (Prosumer prosumer : prosumers) {
			Runnable task = () -> {
				prosumer.produceEnergy();
				prosumer.consumeEnergy();
				// Calculate the average energy of the whole system here
				float averageEnergy = calculateAverageEnergy(prosumers);
				prosumer.balanceEnergy(averageEnergy);
			};
			scheduler.scheduleAtFixedRate(task, 0, 1, TimeUnit.MINUTES);
		}
	}

	private static float calculateAverageEnergy(List<Prosumer> prosumers) {
		float totalEnergy = 0;
		for (Prosumer prosumer : prosumers) {
			totalEnergy += prosumer.getEnergyAvailable();
		}
		return totalEnergy / prosumers.size();
	}
=======
        for (Prosumer prosumer : prosumers) {
            Runnable task = () -> {
                prosumer.produceEnergy();
                prosumer.consumeEnergy();
                // Calculate the average energy of the whole system here
                float averageEnergy = calculateAverageEnergy(prosumers);
                prosumer.balanceEnergy(averageEnergy);
            };
            scheduler.scheduleAtFixedRate(task, 0, 2, TimeUnit.SECONDS);
        }
    }
    
    private static float calculateAverageEnergy(List<Prosumer> prosumers) {
        float totalEnergy = 0;
        for (Prosumer prosumer : prosumers) {
            totalEnergy += prosumer.getEnergyAvailable();
        }
        return totalEnergy / prosumers.size();
    }
>>>>>>> 53b986d93ceab05d920eb7dbe626f24d5d38a447
}
