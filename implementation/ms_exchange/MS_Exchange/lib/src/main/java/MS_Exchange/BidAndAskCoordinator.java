package MS_Exchange;

public class BidAndAskCoordinator {
	ExchangeNetwork network;

	public BidAndAskCoordinator(ExchangeNetwork network) {
		super();
		this.network = network;
	}

	public int coordinatesSlotLoadForProsumerOffer(ProsumerOffer offer) {
		return 1;
	}
}
