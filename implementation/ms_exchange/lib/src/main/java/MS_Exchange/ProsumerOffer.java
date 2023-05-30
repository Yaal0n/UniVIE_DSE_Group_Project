package ms_exchange;

public class ProsumerOffer {
	String prosumerId;
	double bidPrice;
	double bidVolume;
	EOffer offerType;

	public ProsumerOffer(String prosumerId, double bidPrice, double bidVolume, EOffer offerType) {
		super();
		this.prosumerId = prosumerId;
		this.bidPrice = bidPrice;
		this.bidVolume = bidVolume;
		this.offerType = offerType;
	}
}
