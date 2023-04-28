package main;

public class Consumer {
	private String prosumerId;
	private String consumerId;
	private float powerRating;
	private float consumingHours;
	
	public Consumer(String prosumerId, String consumerId, float powerRating, float consumingHours) {
		this.prosumerId = prosumerId;
		this.consumerId = consumerId;
		this.powerRating = powerRating;
		this.consumingHours = consumingHours;
	}
	
	public void simulateConsumption() {
		
	}

	@Override
	public String toString() {
		return "consumerId=" + consumerId + ", powerRating=" + powerRating + ", consumingHours="
				+ consumingHours;
	}
	
	
}
