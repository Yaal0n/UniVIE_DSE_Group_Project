package ms_exchange;
package cf;

public class ExchangeNetwork {
	String ipAdress = "localhost";
	int portNumber = 4000;

	public ExchangeNetwork() {
		super();
	}

	public void getOfferFromProsumer(Auction currentAuction) {
		CallbackObjectGetProsumerOffer callback = new CallbackObjectGetProsumerOffer(currentAuction);
		currentAuction.setOfferDelivered(false);
		// requestor.invoke(EMethodsFromProsumer.sendOfferToExchange, callback);
	}

	public Transaction sendSuccessfulExecutedTransactionsToProsumer() {
		Transaction sendTransaction = new Transaction();
		return sendTransaction;
	}
}
