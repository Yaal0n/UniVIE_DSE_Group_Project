package ms_exchange;

import java.io.Serializable;

import main.*;

public class ProsumerOfferForSending implements Serializable {
	String prosumerId;
	double pricePerVolume;
	double volume;
	String offerType;

	public ProsumerOfferForSending() {
		super();
	}

	public ProsumerOfferForSending(ProsumerOffer p) {
		this.prosumerId = p.prosumerId;
		this.pricePerVolume = p.pricePerVolume;
		this.volume = p.pricePerVolume;
		this.offerType = p.offerType.toString();
	}

	public ProsumerOfferForSending(String prosumerId, double pricePerVolume, double volume, String offerType) {
		this.prosumerId = prosumerId;
		this.pricePerVolume = pricePerVolume;
		this.volume = volume;
		this.offerType = offerType;
	}

	public String getOfferType() {
		return offerType;
	}

	public void setOfferType(String offerType) {
		this.offerType = offerType;
	}

	public double getPricePerVolume() {
		return pricePerVolume;
	}

	public void setPricePerVolume(double pricePerVolume) {
		this.pricePerVolume = pricePerVolume;
	}

	public double getVolume() {
		return volume;
	}

	public void setVolume(double volume) {
		this.volume = volume;
	}

	public String getProsumerId() {
		return prosumerId;
	}

	public void setProsumerId(String prosumerId) {
		this.prosumerId = prosumerId;
	}

	@Override
	public String toString() {
		return "ProsumerOffer [prosumerId=" + prosumerId + ", pricePerVolume=" + pricePerVolume + ", volume=" + volume
				+ ", offerType=" + offerType + "]";
	}
}