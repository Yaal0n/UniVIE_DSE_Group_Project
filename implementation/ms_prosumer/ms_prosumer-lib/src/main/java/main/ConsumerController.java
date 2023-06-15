package main;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/consumers")
public class ConsumerController {

    @Autowired
    private ConsumerService consumerService;

    // Get all Consumers
    @GetMapping
    public ResponseEntity<List<Consumer>> getAllConsumers() {
        return ResponseEntity.ok(consumerService.getAllConsumers());
    }

    // Get Consumer by ID
    @GetMapping("/{id}")
    public ResponseEntity<Consumer> getConsumerById(@PathVariable String id) {
        Consumer consumer = consumerService.getConsumerById(id);
        if (consumer != null) {
            return ResponseEntity.ok(consumer);
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    // Create new Consumer
    @PostMapping
    public ResponseEntity<Consumer> createConsumer(@RequestBody Consumer consumer) {
        return ResponseEntity.ok(consumerService.createConsumer(consumer));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }

    // Update Consumer
    @PutMapping("/{id}")
    public ResponseEntity<Consumer> updateConsumer(@PathVariable String id, @RequestBody Consumer consumer) {
        return ResponseEntity.ok(consumerService.updateConsumer(id, consumer));
    }

    // Delete Consumer
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteConsumer(@PathVariable String id) {
        consumerService.deleteConsumer(id);
        return ResponseEntity.ok("Consumer with ID " + id + " was successfully deleted.");
    }
}

