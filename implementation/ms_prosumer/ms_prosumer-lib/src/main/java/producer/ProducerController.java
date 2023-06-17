package producer;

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
@RequestMapping("/api/producers")
public class ProducerController {

    @Autowired
    private ProducerService producerService;

    // Get all producers
    @GetMapping
    public ResponseEntity<List<Producer>> getAllProducers() {
        return ResponseEntity.ok(producerService.getAllProducers());
    }

    // Get producer by ID
    @GetMapping("/{id}")
    public ResponseEntity<Producer> getProducerById(@PathVariable String id) {
        return ResponseEntity.ok(producerService.getProducerById(id));
    }

    // Create new producer
    @PostMapping
    public ResponseEntity<Producer> createProducer(@RequestBody Producer producer) {
        return ResponseEntity.ok(producerService.createProducer(producer));
    }

    // Update producer
    @PutMapping("/{id}")
    public ResponseEntity<Producer> updateProducer(@PathVariable String id, @RequestBody Producer producer) {
        return ResponseEntity.ok(producerService.updateProducer(id, producer));
    }

    // Delete producer
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProducer(@PathVariable String id) {
        producerService.deleteProducer(id);
        return ResponseEntity.ok("Producer with ID " + id + " was successfully deleted.");
    }
    
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
}
