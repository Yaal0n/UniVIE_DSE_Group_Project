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
	
	public void simulateConsumption() {
		
	}

	@Override
	public String toString() {
		return "consumerId=" + consumerId + ", type=" + type.toString() + ", consumingHours="
				+ consumingHours;
	}
	
	
}
