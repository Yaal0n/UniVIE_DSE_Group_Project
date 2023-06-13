package main;

import java.io.Serializable;
import java.util.Objects;

public class ProsumerOffer implements Serializable {
	private static final long serialVersionUID = 1L;
	public String prosumerId;
	public float pricePerVolume;
	public float volume;
	public EOffer offerType;

	public ProsumerOffer() {
		super();
	}

	public ProsumerOffer(String prosumerId, float pricePerVolume, float volume, EOffer offerType) {
		this.prosumerId = prosumerId;
		this.pricePerVolume = pricePerVolume;
		this.volume = volume;
		this.offerType = offerType;
	}

	public EOffer getOfferType() {
		return offerType;
	}

	public void setOfferType(EOffer offerType) {
		this.offerType = offerType;
	}

	public double getPricePerVolume() {
		return pricePerVolume;
	}

	public void setPricePerVolume(float pricePerVolume) {
		this.pricePerVolume = pricePerVolume;
	}

	public double getVolume() {
		return volume;
	}

	public void setVolume(float volume) {
		this.volume = volume;
	}

	public String getProsumerId() {
		return prosumerId;
	}

	public void setProsumerId(String prosumerId) {
		this.prosumerId = prosumerId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(offerType, pricePerVolume, prosumerId, volume);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ProsumerOffer other = (ProsumerOffer) obj;
		return offerType == other.offerType
				&& Double.doubleToLongBits(pricePerVolume) == Double.doubleToLongBits(other.pricePerVolume)
				&& Objects.equals(prosumerId, other.prosumerId)
				&& Double.doubleToLongBits(volume) == Double.doubleToLongBits(other.volume);
	}

	@Override
	public String toString() {
		return "ProsumerOffer [prosumerId=" + prosumerId + ", pricePerVolume=" + pricePerVolume + ", volume=" + volume
				+ ", offerType=" + offerType + "]";
	}
}
