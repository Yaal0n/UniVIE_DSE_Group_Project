package main;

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
	
	public int getConsumingHours() {
		return this.consumingHours;
	}
	
	public void setConsumerId(String consumerId) {
		this.consumerId = consumerId;
	}
	
	public String getProsumerId() {
		return this.prosumerId;
	}
}
