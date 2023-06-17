package consumer;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import energyCommunity.Day;
import energyCommunity.EnergyCommunity;
import messageData.EPredictionType;
import prosumer.Prosumer;

public class Consumer {
	private String prosumerId;
	private String consumerId;
	private EPredictionType type;
	private int consumingHours;
	
	@JsonCreator
    public Consumer(@JsonProperty("prosumerId") String prosumerId,
                    @JsonProperty("consumerId") String consumerId,
                    @JsonProperty("type") EPredictionType type,
                    @JsonProperty("consumingHours") int consumingHours) {
		this.prosumerId = prosumerId;
		this.consumerId = consumerId;
		this.type = type;
		this.consumingHours = consumingHours;
    }

	
	public EPredictionType getType() {
		return this.type;
	}
	
	public String getConsumerId() {
		return this.consumerId;
	}
	
	public int getConsumingHours() {
		return this.consumingHours;
	}
	
	public void setConsumerId(String consumerId) {
		this.consumerId = consumerId;
	}
	
	public String getProsumerId() {
		return this.prosumerId;
	}
	
	public void consumeEnergy() {
		if (Day.hours <= getConsumingHours()) {
			Prosumer prosumer = EnergyCommunity.findProsumerById(this.prosumerId);
			prosumer.sendRequestToForecast(this);
		}
	}
	
	// REST TEST
	@Override
	public String toString() {
		return "Consumer [comsumerId=" + consumerId + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(consumerId, consumingHours, prosumerId, type);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Consumer other = (Consumer) obj;
		return Objects.equals(consumerId, other.consumerId) && consumingHours == other.consumingHours
				&& Objects.equals(prosumerId, other.prosumerId) && type == other.type;
	}

	
}
