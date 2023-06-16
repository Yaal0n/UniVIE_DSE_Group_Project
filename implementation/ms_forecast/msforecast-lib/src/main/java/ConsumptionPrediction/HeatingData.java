package ConsumptionPrediction;

public class HeatingData extends ConsumptionData {
	
	private double powerInkW = 10; //was initially 10
	private double avgUsageInHour = 3; //was initially 6hours, but the assumption was wrong, as the avg usage time was 6hours in winter, therefore the avg usage time based on 1 year is 3hours 
	
	public HeatingData() {
		super(5, 3);
	}

}
