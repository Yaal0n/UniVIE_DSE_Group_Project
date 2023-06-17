package producer;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import energyCommunity.Day;
import energyCommunity.EnergyCommunity;
import messageData.EPredictionType;
import prosumer.Prosumer;

public class Producer {
	private String prosumerId;
	private String producerId;
	private int producingHours;
	private EPredictionType type;
	
	public Producer(String prosumerId, String producerId, EPredictionType type, int producingHours) {
		this.prosumerId = prosumerId;
		this.producerId = producerId;
		this.type = type;
		this.producingHours = producingHours;
	}
	
	@JsonCreator
    public Producer(@JsonProperty("prosumerId") String prosumerId,
                    @JsonProperty("producerId") String producerId,
                    @JsonProperty("type") String type,
                    @JsonProperty("producingHours") int producingHours) {
		this.prosumerId = prosumerId;
		this.producerId = producerId;
		this.type = EPredictionType.valueOf(type);
		this.producingHours = producingHours;
    }
	
	public EPredictionType getPredictionType() {
		return this.type;
	}
	
	public String getProducerId() {
		return this.producerId;
	}
	
	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}
	
	public int getProducingHours() {
		return this.producingHours;
	}
	
	public String getProsumerId() {
		return this.prosumerId;
	}
	
	public void produceEnergy() {
    	if (Day.hours <= getProducingHours()) {
    		Prosumer prosumer = EnergyCommunity.findProsumerById(this.prosumerId);
    		prosumer.sendRequestToForecast(this);
    	}
    }

	
	// REST TEST
	@Override
	public String toString() {
		return "Producer [producerId=" + producerId + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(producerId, producingHours, prosumerId, type);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Producer other = (Producer) obj;
		return Objects.equals(producerId, other.producerId) && producingHours == other.producingHours
				&& Objects.equals(prosumerId, other.prosumerId) && type == other.type;
	}
	
	
	
}
