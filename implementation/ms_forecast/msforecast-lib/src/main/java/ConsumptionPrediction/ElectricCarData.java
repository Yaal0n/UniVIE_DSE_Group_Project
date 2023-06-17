package ConsumptionPrediction;

import java.util.Random;

public class ElectricCarData extends ConsumptionData {
	private static double lowerPowerLimit = 3; //specifies range of powerInKw an Electric car can have
	private static double upperPowerLimit = 11;
	private static double lowerUsageLimit = 3; //specifies range of average usage of electric cars per day
	private static double upperUsageLimit = 5;
	
	public ElectricCarData() {
		super(lowerPowerLimit, upperPowerLimit, lowerUsageLimit, upperUsageLimit);
	}
	
}
