package main;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Consumer {
	private String prosumerId;
	private String consumerId;
	private EPredictionType type;
	private int consumingHours;
	
	public Consumer(String prosumerId, String consumerId, EPredictionType type, int consumingHours) {
		this.prosumerId = prosumerId;
		this.consumerId = consumerId;
		this.type = type;
		this.consumingHours = consumingHours;
	}
	
	@JsonCreator
    public Consumer(@JsonProperty("prosumerId") String prosumerId,
                    @JsonProperty("consumerId") String consumerId,
                    @JsonProperty("type") String type,
                    @JsonProperty("consumingHours") int consumingHours) {
		this.prosumerId = prosumerId;
		this.consumerId = consumerId;
		this.type = EPredictionType.valueOf(type);
		this.consumingHours = consumingHours;
    }

	
	public EPredictionType getPredictionType() {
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

}
