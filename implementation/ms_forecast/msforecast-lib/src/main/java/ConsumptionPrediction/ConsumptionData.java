package ConsumptionPrediction;

public class ConsumptionData {
	private double powerinkW;
	private double avgUsageInHour;
	
	
	public ConsumptionData(double power, double hours) {
		powerinkW = power;
		avgUsageInHour = hours;
	}
	
	public double getPowerinkW() {
		return this.powerinkW;
	}
	public double getAvgUsageInHour() {
		return this.avgUsageInHour;
	}

	@Override
	public String toString() {
		return "ConsumptionData [powerinkW=" + powerinkW + ", avgUsageInHour=" + avgUsageInHour + "]";
	}
	
	

}
