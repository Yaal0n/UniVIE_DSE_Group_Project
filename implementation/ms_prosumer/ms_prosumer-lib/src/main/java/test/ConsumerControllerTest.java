package test;

import org.junit.jupiter.api.Test;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import consumer.Consumer;

import org.springframework.http.*;
import org.junit.jupiter.api.extension.ExtendWith;

import messageData.EPredictionType;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(TestResultLogger.class)
class ConsumerControllerTest {

    private RestTemplate restTemplate = new RestTemplate();
    private String baseUrl = "http://localhost:8080/api/consumers";

    // Vladimir
    @Test
    void NoConsumer_CreateConsumer_ConsumerIsCreated() {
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
    void ConsumerIsPresented_DeleteConsumer_ConsumerIsDeleted() {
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
        Throwable exception = assertThrows(HttpClientErrorException.BadRequest.class, () -> {
            restTemplate.exchange(
                baseUrl + "/" + consumerIdToDelete, 
                HttpMethod.GET, 
                null, 
                Consumer.class);
        });
        assertEquals("400 : \"No Consumer found with ID " + consumerIdToDelete + "\"", exception.getMessage());
    }
    
    // Florian
    
    @Test
    void givenNoUserWithIDisCreated_MakeUPDATERequest_NewUserWithGivenAttributesIsCreated() {
    	//arrange
    	Consumer consumerToUpdate = new Consumer("prosumer1", "consumerTEST", EPredictionType.HEATING, 4);

    	String consumerIDToUpdate = "consumerTEST";
    	HttpEntity<Consumer> requestEntity = new HttpEntity<>(consumerToUpdate);

    	//act
    	
    	ResponseEntity<Void> response = restTemplate.exchange(
    	        baseUrl + "/" + consumerIDToUpdate,
    	        HttpMethod.PUT,
    	        requestEntity,
    	        Void.class
    	);
    	
    	//assert
    	
    	 ResponseEntity<Consumer> responseGet = restTemplate.exchange(
                 baseUrl + "/" + consumerIDToUpdate, 
                 HttpMethod.GET, 
                 null, 
                 Consumer.class
          );
    	
         assertEquals(responseGet.getBody(), consumerToUpdate);
    }
    
    @Test
    void givenUserWithIDisAlreadyCreated_MakeUPDATERequest_UpdatedUserWithGivenAttributesIsCreated() {
    	//arrange
    	
    	Consumer consumerToUpdate = new Consumer("prosumer1", "consumerTEST", EPredictionType.HOUSEAPPLIANCE, 420);

    	String consumerIDToUpdate = "consumerTEST";
    	HttpHeaders headers = new HttpHeaders();
    	HttpEntity<Consumer> requestEntity = new HttpEntity<>(consumerToUpdate, headers);
    	
    	
    	//act
    	ResponseEntity<Void> response = restTemplate.exchange(
    	        baseUrl + "/" + consumerIDToUpdate,
    	        HttpMethod.PUT,
    	        requestEntity,
    	        Void.class
    	);
    	
    	ResponseEntity<Consumer> responseGet = restTemplate.exchange(
                baseUrl + "/" + consumerIDToUpdate, 
                HttpMethod.GET, 
                null, 
                Consumer.class
         );
    	
    	//assert
        assertEquals(responseGet.getBody(), consumerToUpdate);
    }
    
    // Kili
    
    // ...
    
    // Yugni
    
    // ...
}

