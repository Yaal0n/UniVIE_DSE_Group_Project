package main;

import java.util.Properties;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

import java.io.InputStream;
import java.io.FileNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import consumer.Consumer;
import consumer.ConsumerService;
import consumer.Scheduler;
import energyCommunity.Day;
import energyCommunity.EnergyCommunity;
import messageData.EPredictionType;
import producer.Producer;
import producer.ProducerService;
import prosumer.Prosumer;
import prosumer.ProsumerNetwork;
import storage.Storage;
import storage.StorageManager;
import transaction.TransactionService;

@SpringBootApplication
@ComponentScan(basePackages = {"producer", "consumer", "transaction"})
public class Main {
	
	private static final Logger LOG = LoggerFactory.getLogger(Main.class);
	
	@Value("${ipAddress:localhost}")
    private String ipAddress;
	
	public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
	
	@Bean
    public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
		return args -> {
	    	List<Prosumer> prosumers = new ArrayList<>();
	    	List<Consumer> specialConsumers = new ArrayList<>();
	    	EnergyCommunity.prosumers = new ArrayList<>();
	    	ProducerService producerService = ctx.getBean(ProducerService.class);
	    	ConsumerService consumerService = ctx.getBean(ConsumerService.class);
	    	TransactionService transactionService = ctx.getBean(TransactionService.class);
	    	// Prosumer that will manage the transactions
            Prosumer masterProsumer = null;
	    	
	    	// FOR STORAGES
	    	StorageManager storageManager = new StorageManager(transactionService, Storage.DEFAULT_CAPACITY, Storage.DEFAULT_INACTIVITY_PERIOD); // 1000 kWh and 1 hour
	    	try {
	    		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("config.properties");

	    		if (inputStream != null) {
	    		    Properties props = new Properties();
	    		    props.load(inputStream);
	    		    // Use the properties as needed...
		            int sendPortNumber = 0;
		            int receivePortNumber = 0;
		            int i = 1;
		            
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
		                
		                sendPortNumber = Integer.parseInt(props.getProperty("prosumer" + i + ".sendPortNumber"));
		                receivePortNumber = Integer.parseInt(props.getProperty("prosumer" + i + ".recievePortNumber"));
		                ProsumerNetwork prosumerNetwork = new ProsumerNetwork(ipAddress, sendPortNumber, receivePortNumber);
		
		                Prosumer prosumer = new Prosumer(consumerService, producerService, prosumerId, energyAvailable, initialBalance, producers, consumers, prosumerNetwork);
		                if (i == 1) {
		                	masterProsumer = prosumer;
		                }
		                prosumerNetwork.setProsumer(prosumer);
		                prosumerNetwork.setMasterProsumer(masterProsumer); // set master prosumer to handle the transactions
		                prosumerNetwork.setCommunicationFramework();
		                prosumerNetwork.setStorageManager(storageManager);
	
		                prosumers.add(prosumer);
		                i++;
		            }
		            
		            i = 1;
		            while(props.getProperty("storage" + i + ".id") != null) {
		            	String storageId = props.getProperty("storage" + i + ".id");
		                float energyAvailable = Float.parseFloat(props.getProperty("storage" + i + ".energyAvailable"));
		                float initialBalance = Float.parseFloat(props.getProperty("storage" + i + ".initialBalance"));
		                sendPortNumber = Integer.parseInt(props.getProperty("storage" + i + ".sendPortNumber"));
		                receivePortNumber = Integer.parseInt(props.getProperty("storage" + i + ".recievePortNumber"));
		                
		                ProsumerNetwork prosumerNetwork = new ProsumerNetwork(ipAddress, sendPortNumber, receivePortNumber);
		                
		            	Storage storage = storageManager.createNewStorage(storageId, energyAvailable, initialBalance, prosumerNetwork);
		            	prosumerNetwork.setStorageManager(storageManager);
		            	prosumerNetwork.setProsumer(storage);
		            	prosumerNetwork.setMasterProsumer(masterProsumer); // set master prosumer to handle the transactions
		            	prosumerNetwork.setCommunicationFramework();
		            	EnergyCommunity.prosumers.add(storage);
		            	i++;
		            }
		            
		            storageManager.setSettingsForNetwork(ipAddress, sendPortNumber + 1, receivePortNumber + 1); // IP Address and next available ports
	    		} else {
	    			LOG.error("Property file 'config.properties' not found in the classpath");
	    		    throw new FileNotFoundException("Property file 'config.properties' not found in the classpath");
	    		}
	            
	        } catch (IOException ex) {
	            ex.printStackTrace();
	        }
	    	
	    	LOG.info("Settings from 'config.properties' are read!");	
	    	
	    	EnergyCommunity.prosumers.addAll(prosumers);
	    	Scheduler scheduler = new Scheduler.Builder()
	    	        .setSpecialConsumers(specialConsumers)
	    	        .enableConsumeWhenPriceLow()
	    	        .setThresholdPrice(Prosumer.ENERGY_PRICE)
	    	        .build();
	    	ScheduledExecutorService taskScheduler = Executors.newScheduledThreadPool(prosumers.size());
	
	        Runnable task = () -> {
	        	if (Day.hours == 25) { // simulate day (24 hours)
	        		Day.days++;
	        		Day.hours = 1;
	        	}
	        	LOG.info("Day {}, Hour {}.", Day.days, Day.hours);
	            for (Prosumer prosumer : prosumers) {
	            	
	            	if (!prosumer.getConsumers().isEmpty()) {
		            	for (Consumer consumer : prosumer.getConsumers()) {
		            		if (!scheduler.getSpecialConsumers().contains(consumer)) {
		            			consumer.consumeEnergy();
		            		}
		            	}
	            	}
	            	
	            	if (!prosumer.getProducers().isEmpty()) {
		            	for (Producer producer : prosumer.getProducers()) {
		            		producer.produceEnergy();
		            	}	  
	            	}
	            	
	                // Calculate the average energy of the energy community here
	                float averageEnergy = EnergyCommunity.calculateAverageEnergy();
	                prosumer.balanceEnergy(averageEnergy);              
	            }
	            scheduler.scheduleSpecialConsumers();
	            
	            storageManager.checkAndDeactivateStorages();
            	Storage storage = storageManager.getAvailableStorage();
            	float averageEnergy = EnergyCommunity.calculateAverageEnergy();
            	storage.balanceEnergy(averageEnergy);
            	
            	LOG.info("AVERAGE ENERGY: {}", EnergyCommunity.calculateAverageEnergy());
            	for (Prosumer prosumer : prosumers) {
            		LOG.info("PROSUMER {} HAS {} ENERGY AVAILABLE", prosumer.getId(), prosumer.getEnergyAvailable());
            	}
            	LOG.info("STORAGE {} HAS {} ENERGY AVAILABLE", storageManager.getAvailableStorage().getId(), storageManager.getAvailableStorage().getEnergyAvailable());
	            
	            Day.hours++;
	        };
	        taskScheduler.scheduleAtFixedRate(task, 0, 10, TimeUnit.SECONDS);
		};
	}
}
