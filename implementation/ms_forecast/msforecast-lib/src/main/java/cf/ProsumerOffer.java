package cf;

import java.io.Serializable;

public class ProsumerOffer implements Serializable {
   
	private static final long serialVersionUID = 1L;
	String prosumerId;
    double pricePerVolume;
    double volume;
    EOffer offerType = EOffer.ask;
    
    public ProsumerOffer(String prosumerId, double pricePerVolume, double volume) {
        this.prosumerId = prosumerId;
        this.pricePerVolume = pricePerVolume;
        this.volume = volume;
    }


	@Override
	public String toString() {
		return "ProsumerOffer [prosumerId=" + prosumerId + ", pricePerVolume=" + pricePerVolume + ", volume=" + volume
				+ ", offerType=" + offerType + ", ";
	}

    /*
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
    */
    
    
    
}