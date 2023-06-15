package main;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProducerService extends Observable {

    private List<Producer> producers = new ArrayList<>();

    // Get all producers
    public List<Producer> getAllProducers() {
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
        return producer.orElse(null);
    }

    // Create new producer
    public Producer createProducer(Producer producer) {
        this.producers.add(producer);
        notifyObservers();
        return producer;
    }

    // Update producer
    public Producer updateProducer(String id, Producer newProducer) {
        for (int i = 0; i < this.producers.size(); i++) {
            if (this.producers.get(i).getProducerId().equals(id)) {
                newProducer.setProducerId(id);
                this.producers.set(i, newProducer);
                notifyObservers();
                return newProducer;
            }
        }
        this.producers.add(newProducer);
        notifyObservers();
        return newProducer;
    }

    // Delete producer
    public void deleteProducer(String id) {
        this.producers.removeIf(p -> p.getProducerId().equals(id));
        notifyObservers();
    }
    
    public void addAllProducers(List<Producer> newProducers) {
        this.producers.addAll(newProducers);
    }
}
