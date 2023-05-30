package ms_exchange;

public class ExchangeNetwork {
	String ipAdress = "localhost";
	int portNumber = 4000;
	PollObjectHandlerProsumerOffer pollObjectHandlerProsumerOffer;

	public ExchangeNetwork(String ipAdress, int portNumber,
			PollObjectHandlerProsumerOffer pollObjectHandlerProsumerOffer) {
		super();
		this.ipAdress = ipAdress;
		this.portNumber = portNumber;
		this.pollObjectHandlerProsumerOffer = pollObjectHandlerProsumerOffer;
	}

	public PollObjectHandlerProsumerOffer getOfferFromProsumer() {
		PollObjectHandlerProsumerOffer returnValue = new PollObjectHandlerProsumerOffer(); // requestor.invoke(this.getClass(),
																							// "getOfferFromProsumer");
		return returnValue;
	}

	public Transaction sendSuccessfulExecutedTransactionsToProsumer() {
		Transaction sendTransaction = new Transaction();
		return sendTransaction;
	}
}
