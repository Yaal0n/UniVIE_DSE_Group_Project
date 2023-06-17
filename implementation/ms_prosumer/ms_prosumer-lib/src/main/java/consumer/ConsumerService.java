package consumer;

import org.springframework.stereotype.Service;

import energyCommunity.EnergyCommunity;
import observer.Observable;
import prosumer.Prosumer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ConsumerService extends Observable {
	
	private static final Logger LOG = LoggerFactory.getLogger(ConsumerService.class);

    private List<Consumer> consumers = new ArrayList<>();

    // Get all consumers
    public List<Consumer> getAllConsumers() {
    	LOG.info("GET: All Consumers were returned");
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
    
    public Consumer getConsumerById(String id) {
        Optional<Consumer> consumer = this.consumers.stream().filter(p -> p.getConsumerId().equals(id)).findFirst();
        if (!consumer.isPresent()) {
        	LOG.error("GET: No Consumer found with ID {}", id);
            throw new IllegalArgumentException("No Consumer found with ID " + id); 
        }
        LOG.info("GET: Consumer with ID {} was returned", id);
        return consumer.get();
    }

    // Create new consumer
    public Consumer createConsumer(Consumer consumer) {
    	for (Consumer consumerCheck : this.consumers) {
    		if (consumerCheck.getConsumerId().equals(consumer.getConsumerId())) {
    			LOG.error("POST: Consumer with ID {} already exists", consumer.getConsumerId());
    			throw new IllegalArgumentException("Consumer with ID " + consumer.getConsumerId() + " already exists");
    		}
    	}
    	Prosumer prosumer = EnergyCommunity.findProsumerById(consumer.getProsumerId());
        if (prosumer == null) {
        	LOG.error("POST: No Prosumer found with ID {}", consumer.getProsumerId());
            throw new IllegalArgumentException("No Prosumer found with ID " + consumer.getProsumerId());
        }
        this.consumers.add(consumer);
        LOG.info("POST: Consumer with ID {} was created for Prosumer with ID {}", consumer.getConsumerId(), consumer.getProsumerId());
        notifyObservers();
        return consumer;
    }

    // Update consumer
    public Consumer updateConsumer(String id, Consumer newConsumer) {
    	Prosumer prosumer = EnergyCommunity.findProsumerById(newConsumer.getProsumerId());
        if (prosumer == null) {
        	LOG.error("PUT: No Prosumer found with ID {}", newConsumer.getProsumerId());
            throw new IllegalArgumentException("No Prosumer found with ID " + newConsumer.getProsumerId());
        }
        for (int i = 0; i < this.consumers.size(); i++) {
            if (this.consumers.get(i).getConsumerId().equals(id)) {
                newConsumer.setConsumerId(id);
                this.consumers.set(i, newConsumer);
                LOG.info("PUT: Consumer with ID {} was updated", newConsumer.getConsumerId());
                notifyObservers();
                return newConsumer;
            }
        }
        newConsumer.setConsumerId(id);
        this.consumers.add(newConsumer);
        LOG.info("PUT: Consumer with ID {} was created for Prosumer with ID {}", newConsumer.getConsumerId(), newConsumer.getProsumerId());
        notifyObservers();
        return newConsumer;
    }

    // Delete consumer
    public void deleteConsumer(String id) {
        boolean deleted = this.consumers.removeIf(p -> p.getConsumerId().equals(id));
        if (deleted) {
        	LOG.info("DELETE: Consumer with ID {} was deleted", id);
            notifyObservers();
        } else {
        	LOG.error("DELETE: No Consumer found with ID {}", id);
            throw new IllegalArgumentException("No Consumer found with ID " + id);
        }
    }

    
    public void addAllConsumers(List<Consumer> newConsumers) {
        this.consumers.addAll(newConsumers);
    }
}
