package ms_exchange.errorHandling;

public class MaximumOfBidsOrAsksExceededUncheckedException extends RuntimeException {
	public MaximumOfBidsOrAsksExceededUncheckedException(String message) {
		super(message);
	}
}
