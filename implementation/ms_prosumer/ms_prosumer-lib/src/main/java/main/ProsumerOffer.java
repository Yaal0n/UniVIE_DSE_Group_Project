package main;

import java.io.Serializable;

public class ProsumerOffer implements Serializable {
	private static final long serialVersionUID = 1L;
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
