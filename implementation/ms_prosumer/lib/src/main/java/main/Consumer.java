package main;

public class Consumer {
	private String prosumerId;
	private String consumerId;
	private EPredictionType type;
	private float consumingHours;
	
	public Consumer(String prosumerId, String consumerId, EPredictionType type, float consumingHours) {
		this.prosumerId = prosumerId;
		this.consumerId = consumerId;
		this.type = type;
		this.consumingHours = consumingHours;
	}
	
	public float simulateConsumption() {
		// send simulation request to forecast
		// get float for simulated energy
		return 20;
	}
	
	public EPredictionType getPredictionType() {
		return this.type;
	}
	
	public String getConsumerId() {
		return this.consumerId;
	}
}
