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
	private String baseUrl = "http://localhost:8080/api/consumers";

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
	void ConsumerIsPresented_DeleteConsumer_ConsumerIsDeleted() {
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

	// Florian

	@Test
	@Order(4)
	void givenNoUserWithIDisCreated_MakeUPDATERequest_NewUserWithGivenAttributesIsCreated() {
		// arrange
		Consumer consumerToUpdate = new Consumer("family-house1", "consumerTEST", EPredictionType.HEATING, 4);

		String consumerIDToUpdate = "consumerTEST";
		HttpEntity<Consumer> requestEntity = new HttpEntity<>(consumerToUpdate);

		// act

		ResponseEntity<Void> response = restTemplate.exchange(baseUrl + "/" + consumerIDToUpdate, HttpMethod.PUT,
				requestEntity, Void.class);

		// assert

		ResponseEntity<Consumer> responseGet = restTemplate.exchange(baseUrl + "/" + consumerIDToUpdate, HttpMethod.GET,
				null, Consumer.class);

		assertEquals(responseGet.getBody(), consumerToUpdate);
	}

	@Test
	@Order(5)
	void givenUserWithIDisAlreadyCreated_MakeUPDATERequest_UpdatedUserWithGivenAttributesIsCreated() {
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
	void ConsumerAlreadyCreated_CreateConsumerWithSameId_ConsumerCreationFails() {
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
	void WantToKnowHowMayConsumersIHave_MakeGETRequest_getListOfConsumers() {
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
	// ...

	// Yugni

	// ...
}
