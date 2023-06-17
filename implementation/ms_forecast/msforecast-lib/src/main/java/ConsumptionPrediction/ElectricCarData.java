package ConsumptionPrediction;

import java.util.Random;

public class ElectricCarData extends ConsumptionData {
	private double lowerPowerLimit = 8; //specifies range of powerInKw an Electric car can have
	private double upperPowerLimit = 11;
	private double lowerUsageLimit = 3; //specifies range of average usage of electric cars per day
	private double upperUsageLimit = 5;
	private Random random = new Random();
	
	public ElectricCarData() {
		super(11, 5);
	}
	
	@Override
	public double getPowerinkW() {
		double power = random.nextDouble(lowerPowerLimit, upperPowerLimit);
		
		return power;
	}
	
	@Override
	public double getAvgUsageInHour() {
		double usage = random.nextDouble(lowerUsageLimit, upperUsageLimit);
		
		return usage;
	}
}
