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
	
	public void simulateProduction() {
		
	}

	@Override
	public String toString() {
		return "producerId=" + producerId + ", type=" + type.toString() + ", producingHours="
				+ producingHours;
	}
	
	
}
