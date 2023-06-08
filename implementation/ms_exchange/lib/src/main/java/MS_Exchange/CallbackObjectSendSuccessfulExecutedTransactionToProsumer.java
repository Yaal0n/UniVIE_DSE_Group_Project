package ms_exchange;

import ms_exchange.errorHandling.EOfferTypeIsWrongCheckedException;

public class CallbackObjectSendSuccessfulExecutedTransactionToProsumer {
	boolean isSusccessful;

	public CallbackObjectSendSuccessfulExecutedTransactionToProsumer() {
	}

	public void setResult(ProsumerOffer result) {
		this.isSusccessful = isSusccessful;
	}

	public void executeCallback() throws EOfferTypeIsWrongCheckedException {
		System.out.println("Execute Callback: ");
	}
}
