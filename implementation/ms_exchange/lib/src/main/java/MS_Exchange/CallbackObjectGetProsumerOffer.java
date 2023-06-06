package ms_exchange;

import ms_exchange.errorHandling.EOfferTypeIsWrongCheckedException;

public class CallbackObjectGetProsumerOffer {
	ProsumerOffer result;
	Auction currentAuction;

	public CallbackObjectGetProsumerOffer(Auction currentAuction) {
		super();
		this.currentAuction = currentAuction;
	}

	public void setResult(ProsumerOffer result) {
		this.result = result;
	}

	public void executeCallback() throws EOfferTypeIsWrongCheckedException {
		System.out.println("Execute Callback: ");
		currentAuction.storeNewBidOrAsk(result);
		currentAuction.setOfferDelivered(true);
	}
}
