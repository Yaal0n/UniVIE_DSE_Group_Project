package ms_exchange.errorHandling;

public class TransactionWithoutBidAndAskUncheckedException extends RuntimeException {
	public TransactionWithoutBidAndAskUncheckedException(String message) {
		super(message);
	}
}
