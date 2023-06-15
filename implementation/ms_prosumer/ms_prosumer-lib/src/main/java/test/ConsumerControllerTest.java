package test;

import org.junit.jupiter.api.Test;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import org.junit.jupiter.api.extension.ExtendWith;

import main.Consumer;
import main.EPredictionType;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(TestResultLogger.class)
class ConsumerControllerTest {

    private RestTemplate restTemplate = new RestTemplate();
    private String baseUrl = "http://localhost:8080/api/consumers";

    // Vladimir
    @Test
    void testCreateConsumer() {
        // given
    	Consumer consumer = new Consumer("prosumer1", "consumerTEST", EPredictionType.HEATING, 4);
        HttpEntity<Consumer> request = new HttpEntity<>(consumer);

        // when
        ResponseEntity<Consumer> response = restTemplate.exchange(
                baseUrl,
                HttpMethod.POST,
                request,
                Consumer.class
        );

        // then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("consumerTEST", response.getBody().getConsumerId());
    }

    @Test
    void testDeleteConsumer() {
        // given
        String consumerIdToDelete = "consumerTEST";

        // when
        ResponseEntity<Void> response = restTemplate.exchange(
                baseUrl + "/" + consumerIdToDelete,
                HttpMethod.DELETE,
                null,
                Void.class
        );

        // then
        assertEquals(HttpStatus.OK, response.getStatusCode());

        // Check that the consumer is indeed deleted
        Throwable exception = assertThrows(HttpClientErrorException.NotFound.class, () -> {
            restTemplate.exchange(
                baseUrl + "/" + consumerIdToDelete, 
                HttpMethod.GET, 
                null, 
                Consumer.class);
        });
        assertEquals("404 : [no body]", exception.getMessage());
    }
    
    // Florian
    
    // ...
    
    // Kili
    
    // ...
    
    // Yugni
    
    // ...
}

