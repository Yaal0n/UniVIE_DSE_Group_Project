package ConsumptionPrediction;

public class HouseApplianceData extends ConsumptionData {
	private static double lowerPowerLimit = 7.5; //specifies range of powerInKw an Electric car can have
	private static double upperPowerLimit = 13.275;
	private static double lowerUsageLimit = 1; //specifies range of average usage of electric cars per day
	private static double upperUsageLimit = 4;
	
	
	public HouseApplianceData() {
		super(lowerPowerLimit, upperPowerLimit, lowerUsageLimit, upperUsageLimit);
	}

}
