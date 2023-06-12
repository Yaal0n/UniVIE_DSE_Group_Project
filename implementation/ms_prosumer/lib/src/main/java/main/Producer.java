package main;

public class Producer {
	private String prosumerId;
	private String producerId;
	private float producingHours;
	private EPredictionType type;
	
	public Producer(String prosumerId, String producerId, EPredictionType type, float producingHours) {
		this.prosumerId = prosumerId;
		this.producerId = producerId;
		this.type = type;
		this.producingHours = producingHours;
	}
	
	public float simulateProduction() {
		// send simulation request to forecast
		// get float for simulated energy
		return 20;
	}
	
	public EPredictionType getPredictionType() {
		return this.type;
	}
	
	public String getProducerId() {
		return this.producerId;
	}
}
