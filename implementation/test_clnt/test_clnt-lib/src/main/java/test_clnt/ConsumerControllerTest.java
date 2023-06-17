package test_clnt;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import test_data.Consumer;
import test_data.EPredictionType;

@TestMethodOrder(OrderAnnotation.class)
@ExtendWith(TestResultLogger.class)
class ConsumerControllerTest {

	private RestTemplate restTemplate = new RestTemplate();
	private String baseUrl = Config.getBaseUrl();


	// Vladimir
	@Test
	@Order(1)
	void NoConsumer_CreateConsumer_ConsumerIsCreated() {
		// given
		Consumer consumer = new Consumer("family-house1", "consumerTEST", EPredictionType.HEATING, 4);
		HttpEntity<Consumer> request = new HttpEntity<>(consumer);

		// when
		ResponseEntity<Consumer> response = restTemplate.exchange(baseUrl, HttpMethod.POST, request, Consumer.class);

		// then
		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertNotNull(response.getBody());
		assertEquals("consumerTEST", response.getBody().getConsumerId());
	}

	@Test
	@Order(3)
	void ConsumerPresent_DeleteConsumer_ConsumerDeleted() {
		// given
		String consumerIdToDelete = "consumerTEST";

		// when
		ResponseEntity<Void> response = restTemplate.exchange(baseUrl + "/" + consumerIdToDelete, HttpMethod.DELETE,
				null, Void.class);

		// then
		assertEquals(HttpStatus.OK, response.getStatusCode());

		// Check that the consumer is indeed deleted
		Throwable exception = assertThrows(HttpClientErrorException.BadRequest.class, () -> {
			restTemplate.exchange(baseUrl + "/" + consumerIdToDelete, HttpMethod.GET, null, Consumer.class);
		});
		assertEquals("400 : \"No Consumer found with ID " + consumerIdToDelete + "\"", exception.getMessage());
	}
	
	@Test
	@Order(7)
	void NoConsumer_GetConsumerById_NotFoundReturned() {
	    // given
	    String nonExistentConsumerId = "nonexistentID";

	    // when
	    Throwable exception = assertThrows(HttpClientErrorException.BadRequest.class, () -> {
	        restTemplate.exchange(baseUrl + "/" + nonExistentConsumerId, HttpMethod.GET, null, Consumer.class);
	    });

	    // then
	    assertEquals("400 : \"No Consumer found with ID " + nonExistentConsumerId + "\"", exception.getMessage());
	}
	
	@Test
	@Order(8)
	void ConsumerPresent_UpdateConsumerWithInvalidProsumerId_BadRequestReturned() {
	    // given
		String invalidProsumerId = "invalidProsumerId";
	    Consumer consumerToUpdate = new Consumer(invalidProsumerId, "consumerTEST", EPredictionType.HEATING, 4);
	    String consumerIDToUpdate = "consumerTEST";
	    HttpEntity<Consumer> requestEntity = new HttpEntity<>(consumerToUpdate);

	    // when
	    Throwable exception = assertThrows(HttpClientErrorException.BadRequest.class, () -> {
	        restTemplate.exchange(baseUrl + "/" + consumerIDToUpdate, HttpMethod.PUT, requestEntity, Void.class);
	    });

	    // then
	    assertEquals("400 : \"No Prosumer found with ID " + invalidProsumerId + "\"", exception.getMessage());
	}
	
	@Test
	@Order(9)
	void NoConsumer_DeleteConsumer_NotFoundReturned() {
	    // given
	    String nonExistentConsumerId = "nonexistentID";

	    // when
	    Throwable exception = assertThrows(HttpClientErrorException.BadRequest.class, () -> {
	        restTemplate.exchange(baseUrl + "/" + nonExistentConsumerId, HttpMethod.DELETE, null, Void.class);
	    });

	    // then
	    assertEquals("400 : \"No Consumer found with ID " + nonExistentConsumerId + "\"", exception.getMessage());
	}
	
	@Test
	@Order(10)
	void ProsumerExists_CreateConsumerWithDifferentAttributes_ConsumerCreated() {
	    // given
		String newConsumerId = "consumerTEST";
	    Consumer consumerToCreate = new Consumer("family-house1", newConsumerId, EPredictionType.HEATING, 5);
	    HttpEntity<Consumer> request = new HttpEntity<>(consumerToCreate);

	    // when
	    ResponseEntity<Consumer> response = restTemplate.exchange(baseUrl, HttpMethod.POST, request, Consumer.class);

	    // then
	    assertEquals(HttpStatus.OK, response.getStatusCode());
	    assertNotNull(response.getBody());
	    assertEquals(newConsumerId, response.getBody().getConsumerId());
	    assertEquals("family-house1", response.getBody().getProsumerId());
	    
	    // Clean 
 		@SuppressWarnings("unused")
		ResponseEntity<Void> responseToDelete = restTemplate.exchange(baseUrl + "/" + newConsumerId, HttpMethod.DELETE,
 				null, Void.class);
 		assertEquals(HttpStatus.OK, response.getStatusCode());

 		// Check that the consumer is indeed deleted
 		Throwable exception = assertThrows(HttpClientErrorException.BadRequest.class, () -> {
 			restTemplate.exchange(baseUrl + "/" + newConsumerId, HttpMethod.GET, null, Consumer.class);
 		});
 		assertEquals("400 : \"No Consumer found with ID " + newConsumerId + "\"", exception.getMessage());
	}
	
	@Test
	@Order(11)
	void ConsumerPresent_GetConsumer_ConsumerReturned() {
	    // given
	    String existingConsumerId = "consumerTEST";
	    Consumer consumer = new Consumer("family-house1", existingConsumerId, EPredictionType.HEATING, 4);
	    HttpEntity<Consumer> request = new HttpEntity<>(consumer);
	    restTemplate.exchange(baseUrl, HttpMethod.POST, request, Consumer.class);

	    // when
	    ResponseEntity<Consumer> response = restTemplate.exchange(baseUrl + "/" + existingConsumerId, HttpMethod.GET, null, Consumer.class);

	    // then
	    assertEquals(HttpStatus.OK, response.getStatusCode());
	    assertNotNull(response.getBody());
	    assertEquals(existingConsumerId, response.getBody().getConsumerId());
	    
	    // Clean 
	    @SuppressWarnings("unused")
		ResponseEntity<Void> responseToDelete = restTemplate.exchange(baseUrl + "/" + existingConsumerId, HttpMethod.DELETE,
	            null, Void.class);
	    assertEquals(HttpStatus.OK, response.getStatusCode());
	}

	// Florian

	@Test
	@Order(4)
	void NoConsumer_UpdateConsumer_ConsumerCreated() {
		// arrange
		Consumer consumerToUpdate = new Consumer("family-house1", "consumerTEST", EPredictionType.HEATING, 4);

		String consumerIDToUpdate = "consumerTEST";
		HttpEntity<Consumer> requestEntity = new HttpEntity<>(consumerToUpdate);

		// act

		@SuppressWarnings("unused")
		ResponseEntity<Void> response = restTemplate.exchange(baseUrl + "/" + consumerIDToUpdate, HttpMethod.PUT,
				requestEntity, Void.class);

		// assert

		ResponseEntity<Consumer> responseGet = restTemplate.exchange(baseUrl + "/" + consumerIDToUpdate, HttpMethod.GET,
				null, Consumer.class);

		assertEquals(responseGet.getBody(), consumerToUpdate);
	}

	@Test
	@Order(5)
	void ConsumerPresent_UpdateConsumer_ConsumerUpdated() {
		// arrange

		Consumer consumerToUpdate = new Consumer("family-house1", "consumerTEST", EPredictionType.HOUSEAPPLIANCE, 420);

		String consumerIDToUpdate = "consumerTEST";
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Consumer> requestEntity = new HttpEntity<>(consumerToUpdate, headers);

		// act
		ResponseEntity<Void> response = restTemplate.exchange(baseUrl + "/" + consumerIDToUpdate, HttpMethod.PUT,
				requestEntity, Void.class);

		ResponseEntity<Consumer> responseGet = restTemplate.exchange(baseUrl + "/" + consumerIDToUpdate, HttpMethod.GET,
				null, Consumer.class);

		// assert
		assertEquals(responseGet.getBody(), consumerToUpdate);
		
		// Vladimir
		// Clean 
		@SuppressWarnings("unused")
		ResponseEntity<Void> responseToDelete = restTemplate.exchange(baseUrl + "/" + consumerIDToUpdate, HttpMethod.DELETE,
				null, Void.class);
		assertEquals(HttpStatus.OK, response.getStatusCode());

		// Check that the consumer is indeed deleted
		Throwable exception = assertThrows(HttpClientErrorException.BadRequest.class, () -> {
			restTemplate.exchange(baseUrl + "/" + consumerIDToUpdate, HttpMethod.GET, null, Consumer.class);
		});
		assertEquals("400 : \"No Consumer found with ID " + consumerIDToUpdate + "\"", exception.getMessage());
	}

	// Kili

	@Test
	@Order(2)
	void ConsumerExists_CreateConsumerWithSameId_BadRequestReturned() {
		// Arrange
		Consumer existingConsumer = new Consumer("family-house1", "consumerTEST", EPredictionType.HEATING, 4);
		HttpEntity<Consumer> request = new HttpEntity<>(existingConsumer);
		String expectedErrorMessage = "Consumer with ID consumerTEST already exists";
		// Act
		assertDoesNotThrow(() -> {
			try {
				restTemplate.exchange(baseUrl, HttpMethod.POST, request, Consumer.class);
				fail("Expected HttpClientErrorException to be thrown, but no exception was thrown.");
			} catch (HttpClientErrorException.BadRequest exception) {
				// Assert the error message
				String actualErrorMessage = exception.getMessage();
				assertTrue(actualErrorMessage.contains(expectedErrorMessage));
			}
		});
	}

	@Test
	@Order(6)
	void ConsumersPresent_GetAllConsumers_ConsumerListReturned() {
		// Arrange
		int expectedSizeOfList = 6;
		// Act
		ResponseEntity<List<Consumer>> response = restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<Consumer>>() {
				});

		// then
		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertNotNull(response.getBody());
		assertEquals(response.getBody().size(), expectedSizeOfList);
	}

	// Yugni
	
	@Test
	@Order(12)
	void ConsumerWithSpecificIDIsPresent_DeleteConsumerWithDifferentID_ExpectException() {		
		String consumerID = "consumer1234";
		Consumer consumer = new Consumer("manufacturing-building1", consumerID, EPredictionType.HEATING, 10);
		HttpEntity<Consumer> requestBody = new HttpEntity<>(consumer);
		String deleteConsumerID = "consumer4321";
		
		
		ResponseEntity<Consumer> response = restTemplate.exchange(baseUrl, HttpMethod.POST, requestBody, Consumer.class);
		
		assertEquals(HttpStatus.OK, response.getStatusCode());
		Throwable exception = assertThrows(HttpClientErrorException.BadRequest.class, () -> {
			restTemplate.exchange(baseUrl + "/" + deleteConsumerID, HttpMethod.DELETE, null, Consumer.class);
		});
		assertEquals("400 : \"No Consumer found with ID " + deleteConsumerID + "\"", exception.getMessage());
		// Vladimir
 		// Clean 
 		@SuppressWarnings("unused")
 		ResponseEntity<Void> responseToDelete = restTemplate.exchange(baseUrl + "/" + consumerID, HttpMethod.DELETE,
 				null, Void.class);
 		assertEquals(HttpStatus.OK, response.getStatusCode());

 		// Check that the consumer is indeed deleted
 		Throwable exception2 = assertThrows(HttpClientErrorException.BadRequest.class, () -> {
 			restTemplate.exchange(baseUrl + "/" + consumerID, HttpMethod.GET, null, Consumer.class);
 		});
 		assertEquals("400 : \"No Consumer found with ID " + consumerID + "\"", exception2.getMessage());
	}
	
	@Test
    @Order(13)
    void ProducerWithIDIsPresent_GetConsumerWithSameID_ExpectCorrectConsumer() {        
        String consumerID = "consumer69";
        Consumer consumer = new Consumer("manufacturing-building1", consumerID, EPredictionType.HEATING, 10);
        HttpEntity<Consumer> requestBody = new HttpEntity<>(consumer);
        
        
        ResponseEntity<Consumer> response = restTemplate.exchange(baseUrl, HttpMethod.POST, requestBody, Consumer.class);

        ResponseEntity<Consumer> getConsumerResponse = restTemplate.exchange(baseUrl + "/" + consumerID, HttpMethod.GET, null, Consumer.class);
            
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(HttpStatus.OK, getConsumerResponse.getStatusCode());    
        assertEquals(getConsumerResponse.getBody(), consumer);
        
        // Vladimir
 		// Clean 
 		@SuppressWarnings("unused")
 		ResponseEntity<Void> responseToDelete = restTemplate.exchange(baseUrl + "/" + consumerID, HttpMethod.DELETE,
 				null, Void.class);
 		assertEquals(HttpStatus.OK, response.getStatusCode());

 		// Check that the consumer is indeed deleted
 		Throwable exception = assertThrows(HttpClientErrorException.BadRequest.class, () -> {
 			restTemplate.exchange(baseUrl + "/" + consumerID, HttpMethod.GET, null, Consumer.class);
 		});
 		assertEquals("400 : \"No Consumer found with ID " + consumerID + "\"", exception.getMessage());
    }
}
