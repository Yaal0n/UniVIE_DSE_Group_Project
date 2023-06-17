package producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import consumer.ConsumerService;
import energyCommunity.EnergyCommunity;
import observer.Observable;
import prosumer.Prosumer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProducerService extends Observable {
	
	private static final Logger LOG = LoggerFactory.getLogger(ConsumerService.class);

    private List<Producer> producers = new ArrayList<>();

    // Get all producers
    public List<Producer> getAllProducers() {
    	LOG.info("GET: All Producers were returned");
        return this.producers;
    }
    
    public List<Producer> getAllProducersByProsumerId(String prosumerId) {
    	List<Producer> producersByProsumerId = new ArrayList<>();
    	for (Producer producer : this.producers) {
    		if (producer.getProsumerId().equals(prosumerId)) {
    			producersByProsumerId.add(producer);
    		}
    	}
        return producersByProsumerId;
    }

    // Get producer by ID
    public Producer getProducerById(String id) {
    	Optional<Producer> producer = this.producers.stream().filter(p -> p.getProducerId().equals(id)).findFirst();
        if (!producer.isPresent()) {
        	LOG.error("GET: No Producer found with ID {}", id);
            throw new IllegalArgumentException("No Producer found with ID " + id); 
        }
        LOG.info("GET: Producer with ID {} was returned", id);
        return producer.get();
    }

    // Create new producer
    public Producer createProducer(Producer producer) {
    	for (Producer producerCheck : this.producers) {
    		if (producerCheck.getProducerId().equals(producer.getProducerId())) {
    			LOG.error("POST: Producer with ID {} already exists", producer.getProducerId());
    			throw new IllegalArgumentException("Producer with ID " + producer.getProducerId() + " already exists");
    		}
    	}
    	Prosumer prosumer = EnergyCommunity.findProsumerById(producer.getProsumerId());
        if (prosumer == null) {
        	LOG.error("POST: No Prosumer found with ID {}", producer.getProsumerId());
            throw new IllegalArgumentException("No Prosumer found with ID " + producer.getProsumerId());
        }
        this.producers.add(producer);
        LOG.info("POST: Producer with ID {} was created for Prosumer with ID {}", producer.getProducerId(), producer.getProsumerId());
        notifyObservers();
        return producer;
    }

    // Update producer
    public Producer updateProducer(String id, Producer newProducer) {
    	Prosumer prosumer = EnergyCommunity.findProsumerById(newProducer.getProsumerId());
        if (prosumer == null) {
        	LOG.error("PUT: No Prosumer found with ID {}", newProducer.getProsumerId());
            throw new IllegalArgumentException("No Prosumer found with ID " + newProducer.getProsumerId());
        }
        for (int i = 0; i < this.producers.size(); i++) {
            if (this.producers.get(i).getProducerId().equals(id)) {
            	newProducer.setProducerId(id);
                this.producers.set(i, newProducer);
                LOG.info("PUT: Producer with ID {} was updated", newProducer.getProducerId());
                notifyObservers();
                return newProducer;
            }
        }
        newProducer.setProducerId(id);
        this.producers.add(newProducer);
        LOG.info("PUT: Producer with ID {} was created for Prosumer with ID {}", newProducer.getProducerId(), newProducer.getProsumerId());
        notifyObservers();
        return newProducer;
    }

    // Delete producer
    public void deleteProducer(String id) {
    	boolean deleted = this.producers.removeIf(p -> p.getProducerId().equals(id));
        if (deleted) {
        	LOG.info("DELETE: Producer with ID {} was deleted", id);
            notifyObservers();
        } else {
        	LOG.error("DELETE: No Producer found with ID {}", id);
            throw new IllegalArgumentException("No Producer found with ID " + id);
        }
    }
    
    public void addAllProducers(List<Producer> newProducers) {
        this.producers.addAll(newProducers);
    }
}
