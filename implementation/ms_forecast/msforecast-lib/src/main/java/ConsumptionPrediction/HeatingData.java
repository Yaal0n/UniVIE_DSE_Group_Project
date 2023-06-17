package ConsumptionPrediction;

public class HeatingData extends ConsumptionData {
	private static double lowerPowerLimit = 7; //specifies range of powerInKw an Electric car can have
	private static double upperPowerLimit = 10;
	private static double lowerUsageLimit = 3; //specifies range of average usage of electric cars per day
	private static double upperUsageLimit = 9;
	 
	
	public HeatingData() {
		super(lowerPowerLimit, upperPowerLimit, lowerUsageLimit, upperUsageLimit);
	}

}
