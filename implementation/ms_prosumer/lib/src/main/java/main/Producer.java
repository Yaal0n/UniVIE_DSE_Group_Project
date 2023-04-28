package main;

public class Producer {
	private String prosumerId;
	private String producerId;
	private float powerRating;
	private float producingHours;
	
	public Producer(String prosumerId, String producerId, float powerRating, float producingHours) {
		this.prosumerId = prosumerId;
		this.producerId = producerId;
		this.powerRating = powerRating;
		this.producingHours = producingHours;
	}
	
	public void simulateProduction() {
		
	}

	@Override
	public String toString() {
		return "producerId=" + producerId + ", powerRating=" + powerRating + ", producingHours="
				+ producingHours;
	}
	
	
}
