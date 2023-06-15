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
    public Consumer getConsumerById(String id) {
        Optional<Consumer> consumer = this.consumers.stream().filter(p -> p.getConsumerId().equals(id)).findFirst();
        return consumer.orElse(null);
    }

    // Create new consumer
    public Consumer createConsumer(Consumer consumer) {
        this.consumers.add(consumer);
        notifyObservers();
        return consumer;
    }

    // Update consumer
    public Consumer updateConsumer(String id, Consumer newConsumer) {
        for (int i = 0; i < this.consumers.size(); i++) {
            if (this.consumers.get(i).getConsumerId().equals(id)) {
                newConsumer.setConsumerId(id);
                this.consumers.set(i, newConsumer);
                notifyObservers();
                return newConsumer;
            }
        }
        this.consumers.add(newConsumer);
        notifyObservers();
        return newConsumer;
    }

    // Delete consumer
    public boolean deleteConsumer(String id) {
        boolean deleted = this.consumers.removeIf(p -> p.getConsumerId().equals(id));
        if (deleted) {
            notifyObservers();
        }
        return deleted;
    }

    
    public void addAllConsumers(List<Consumer> newConsumers) {
        this.consumers.addAll(newConsumers);
    }
}
