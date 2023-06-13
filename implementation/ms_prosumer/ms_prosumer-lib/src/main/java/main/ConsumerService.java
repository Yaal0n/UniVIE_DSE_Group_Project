package main;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ConsumerService {

    private List<Consumer> consumers = new ArrayList<>();

    // Get all consumers
    public List<Consumer> getAllConsumers() {
        return this.consumers;
    }

    // Get consumer by ID
    public Consumer getConsumerById(String id) {
        Optional<Consumer> consumer = this.consumers.stream().filter(p -> p.getConsumerId().equals(id)).findFirst();
        return consumer.orElse(null);
    }

    // Create new consumer
    public Consumer createConsumer(Consumer consumer) {
        this.consumers.add(consumer);
        return consumer;
    }

    // Update consumer
    public Consumer updateConsumer(String id, Consumer newConsumer) {
        for (int i = 0; i < this.consumers.size(); i++) {
            if (this.consumers.get(i).getConsumerId().equals(id)) {
                newConsumer.setConsumerId(id);
                this.consumers.set(i, newConsumer);
                return newConsumer;
            }
        }
        return null;
    }

    // Delete consumer
    public void deleteConsumer(String id) {
        this.consumers.removeIf(p -> p.getConsumerId().equals(id));
    }
    
    public void addAllConsumers(List<Consumer> newConsumers) {
        this.consumers.addAll(newConsumers);
    }
}
