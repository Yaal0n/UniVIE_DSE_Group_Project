package main;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ConsumerService extends Observable {

    private List<Consumer> consumers = new ArrayList<>();

    // Get all consumers
    public List<Consumer> getAllConsumers() {
        return this.consumers;
    }
    
    public List<Consumer> getAllConsumersByProsumerId(String prosumerId) {
    	List<Consumer> consumersByProsumerId = new ArrayList<>();
    	for (Consumer consumer : this.consumers) {
    		if (consumer.getProsumerId().equals(prosumerId)) {
    			consumersByProsumerId.add(consumer);
    		}
    	}
        return consumersByProsumerId;
    }


 // Get consumer by ID
//    public Consumer getConsumerById(String id) {
//        Optional<Consumer> consumer = this.consumers.stream().filter(p -> p.getConsumerId().equals(id)).findFirst();
//        return consumer.orElseThrow(() -> new IllegalArgumentException("No Consumer found with ID: " + id));
//    }
    
    public Consumer getConsumerById(String id) {
        Optional<Consumer> consumer = this.consumers.stream().filter(p -> p.getConsumerId().equals(id)).findFirst();
        if (!consumer.isPresent()) {
            System.err.println("No Consumer found with ID: " + id); // Make LOG!!!
            throw new IllegalArgumentException("No Consumer found with ID: " + id); 
        }
        return consumer.get();
    }

    // Create new consumer
    public Consumer createConsumer(Consumer consumer) {
    	Prosumer prosumer = EnergyCommunity.findProsumerById(consumer.getProsumerId());
        if (prosumer == null) {
        	System.err.println("No Prosumer found with ID: " + consumer.getProsumerId()); // Make LOG!!!
            throw new IllegalArgumentException("No Prosumer found with ID: " + consumer.getProsumerId());
        }
        this.consumers.add(consumer);
        notifyObservers();
        return consumer;
    }

    // Update consumer
    public Consumer updateConsumer(String id, Consumer newConsumer) {
    	Prosumer prosumer = EnergyCommunity.findProsumerById(newConsumer.getProsumerId());
        if (prosumer == null) {
        	System.err.println("No Prosumer found with ID: " + newConsumer.getProsumerId()); // Make LOG!!!
            throw new IllegalArgumentException("No Prosumer found with ID: " + newConsumer.getProsumerId());
        }
        for (int i = 0; i < this.consumers.size(); i++) {
            if (this.consumers.get(i).getConsumerId().equals(id)) {
                newConsumer.setConsumerId(id);
                this.consumers.set(i, newConsumer);
                notifyObservers();
                return newConsumer;
            }
        }
        newConsumer.setConsumerId(id);
        this.consumers.add(newConsumer);
        notifyObservers();
        return newConsumer;
    }

    // Delete consumer
    public void deleteConsumer(String id) {
        boolean deleted = this.consumers.removeIf(p -> p.getConsumerId().equals(id));
        if (deleted) {
            notifyObservers();
        } else {
        	System.err.println("No Consumer found with ID: " + id); // Make LOG!!!
            throw new IllegalArgumentException("No Consumer found with ID: " + id);
        }
    }

    
    public void addAllConsumers(List<Consumer> newConsumers) {
        this.consumers.addAll(newConsumers);
    }
}
