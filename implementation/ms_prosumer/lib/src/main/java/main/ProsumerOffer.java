package main;

public class ProsumerOffer {
	private String prosumerId;
	private float volume;
	private float price;
	private EOffer offerType;
	
	public ProsumerOffer(String prosumerId, float volume, float price, EOffer offerType) {
		this.prosumerId = prosumerId;
		this.volume = volume;
		this.price = price;
		this.offerType = offerType;
	}
}
