package ConsumptionPrediction;

import java.util.Random;

public class ConsumptionData {
	private double lowerPowerLimit;//specifies range of powerInKw an Electric car can have
	private double upperPowerLimit;
	private double lowerUsageLimit;//specifies range of average usage of electric cars per day
	private double upperUsageLimit;
	private Random random = new Random();
	
	
	public ConsumptionData(double lowerpower, double upperpower, double lowerhours, double upperhours) {
		lowerPowerLimit = lowerpower;
		upperPowerLimit = upperpower;
		lowerUsageLimit = lowerhours;
		upperUsageLimit = upperhours;
	}
	
	public double getPowerinkW() {
		double power = random.nextDouble(lowerPowerLimit, upperPowerLimit);
		
		return power;
	}
	
	public double getAvgUsageInHour() {
		double usage = random.nextDouble(lowerUsageLimit, upperUsageLimit);
		
		return usage;
	}

	@Override
	public String toString() {
		return "ConsumptionData [powerinkW=" + getPowerinkW() + ", avgUsageInHour=" + getAvgUsageInHour() + "]";
	}
	
	

}
