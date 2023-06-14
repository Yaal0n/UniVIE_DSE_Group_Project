package main;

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
}
