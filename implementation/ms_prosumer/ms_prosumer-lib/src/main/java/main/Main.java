package main;

import java.util.Properties;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.io.FileReader;
import java.io.IOException;
import java.time.Instant;
import java.util.List;
import java.util.ArrayList;

import java.util.Map;
import java.util.HashMap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Main {
	
	public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
	
	@Bean
    public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
		return args -> {
	    	List<Prosumer> prosumers = new ArrayList<>();
	    	List<Consumer> specialConsumers = new ArrayList<>();
	    	ProducerService producerService = ctx.getBean(ProducerService.class);
	    	ConsumerService consumerService = ctx.getBean(ConsumerService.class);
	    	TransactionService transactionService = ctx.getBean(TransactionService.class);
	    	
	    	// FOR STORAGES
	    	StorageManager storageManager = new StorageManager(transactionService, 1000.0f, 3600000L); // 1000 kWh and 1 hour
	    	try {
	            FileReader reader = new FileReader("./config.properties"); 
	            Properties props = new Properties(); 
	            props.load(reader);
	            
	            
	            int i = 1;
	            while(props.getProperty("storage" + i + ".id") != null) {
	            	String storageId = props.getProperty("storage" + i + ".id");
	                float energyAvailable = Float.parseFloat(props.getProperty("storage" + i + ".energyAvailable"));
	                float initialBalance = Float.parseFloat(props.getProperty("storage" + i + ".initialBalance"));
	                String ipAddress = props.getProperty("storage" + i + ".ipAddress");
	                int sendPortNumber = Integer.parseInt(props.getProperty("storage" + i + ".sendPortNumber"));
	                int recievePortNumber = Integer.parseInt(props.getProperty("storage" + i + ".recievePortNumber"));
	                
	                ProsumerNetwork prosumerNetwork = new ProsumerNetwork(ipAddress, sendPortNumber, recievePortNumber);
	                
	            	storageManager.createNewStorage(storageId, energyAvailable, initialBalance, prosumerNetwork);
	            	
	            	prosumerNetwork.setStorageManager(storageManager);
	            	i++;
	            }
	            
	            i = 1;
	            while(props.getProperty("prosumer" + i + ".id") != null) {
	                String prosumerId = props.getProperty("prosumer" + i + ".id");
	                float energyAvailable = Float.parseFloat(props.getProperty("prosumer" + i + ".energyAvailable"));
	                float initialBalance = Float.parseFloat(props.getProperty("prosumer" + i + ".initialBalance"));
	
	                List<Producer> producers = new ArrayList<>();
	                int producerCount = Integer.parseInt(props.getProperty("prosumer" + i + ".producer.count"));
	                for (int j = 1; j <= producerCount; j++) {
	                    String producerId = props.getProperty("prosumer" + i + ".producer" + j + ".id");
	                    EPredictionType type = EPredictionType.valueOf(props.getProperty("prosumer" + i + ".producer" + j + ".type"));
	                    int producingHours = Integer.parseInt(props.getProperty("prosumer" + i + ".producer" + j + ".producingHours"));
	                    Producer newProducer = new Producer(prosumerId, producerId, type, producingHours);
	                    producers.add(newProducer);
	                }
	                
	                producerService.addAllProducers(producers);
	
	                List<Consumer> consumers = new ArrayList<>();
	                int consumerCount = Integer.parseInt(props.getProperty("prosumer" + i + ".consumer.count"));
	                for (int j = 1; j <= consumerCount; j++) {
	                    String consumerId = props.getProperty("prosumer" + i + ".consumer" + j + ".id");
	                    EPredictionType type = EPredictionType.valueOf(props.getProperty("prosumer" + i + ".consumer" + j + ".type"));
	                    int consumingHours = Integer.parseInt(props.getProperty("prosumer" + i + ".consumer" + j + ".consumingHours"));
	                    Consumer newConsumer = new Consumer(prosumerId, consumerId, type, consumingHours);
	                    consumers.add(newConsumer);
	                    if (type == EPredictionType.ECAR) {
	                    	specialConsumers.add(newConsumer);
	                    }
	                }
	                
	                consumerService.addAllConsumers(consumers);
	                
	                String ipAddress = props.getProperty("prosumer" + i + ".ipAddress");
	                int sendPortNumber = Integer.parseInt(props.getProperty("prosumer" + i + ".sendPortNumber"));
	                int recievePortNumber = Integer.parseInt(props.getProperty("prosumer" + i + ".recievePortNumber"));
	                ProsumerNetwork prosumerNetwork = new ProsumerNetwork(ipAddress, sendPortNumber, recievePortNumber);
	
	                Prosumer prosumer = new Prosumer(consumerService, producerService, prosumerId, energyAvailable, initialBalance, producers, consumers, prosumerNetwork);
	                prosumerNetwork.setProsumer(prosumer);
	                prosumerNetwork.setCommunicationFramework();
	                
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
	    	
	    	// TEST
	    	// Thread.sleep(5000);
	    	
	    	EnergyCommunity.prosumers = prosumers;
	    	Scheduler scheduler = new Scheduler.Builder()
	    	        .setSpecialConsumers(specialConsumers)
	    	        .enableConsumeWhenPriceLow()
	    	        .build();
	    	ScheduledExecutorService taskScheduler = Executors.newScheduledThreadPool(prosumers.size());
	
	        Runnable task = () -> {
	        	if (Day.hours == 25) {
	        		Day.hours = 1;
	        	}
	        	System.out.println(Day.hours);
	            for (Prosumer prosumer : prosumers) {
	            	
	            	
	            	// REST TEST
	            	//System.out.println("Prosumer " + prosumer.getId() + prosumer.getProducers().toString() + prosumer.getConsumers().toString());
	            	
	            	
	            	
	            	for (Consumer consumer : prosumer.getConsumers()) {
//	            		if (!scheduler.getSpecialConsumers().contains(consumer)) {
//	            			consumer.consumeEnergy();
//	            		}
	            		
	            		consumer.consumeEnergy();
	            	}
	            	
	            	for (Producer producer : prosumer.getProducers()) {
	            		producer.produceEnergy();
	            	}	                
	            	
	            	
//	                // Calculate the average energy of the whole system here
//	                float averageEnergy = EnergyCommunity.calculateAverageEnergy();
//	                prosumer.balanceEnergy(averageEnergy);
	            }
	            // scheduler.scheduleSpecialConsumers();
	            
	            
	            // TEST STORAGE
	            //System.out.println(storageManager.toString());
	            
	         // Define some example data
	            int transactionId = 1;
	            Map<String, EOffer> prosumerOffers = new HashMap<>();
	            prosumerOffers.put("prosumer1", EOffer.Bid);
	            Instant timestamp = Instant.now();
	            float price = 100.0f;
	            float energy = 50.0f;

	            // Create the Transaction
	            Transaction transaction = new Transaction(transactionId, prosumerOffers, timestamp, price, energy);

	            // Now you can store it
	            storageManager.storeTransaction(transaction);
	            Day.hours++;
	        };
	        taskScheduler.scheduleAtFixedRate(task, 10, 30, TimeUnit.SECONDS);
		};
	}
}
