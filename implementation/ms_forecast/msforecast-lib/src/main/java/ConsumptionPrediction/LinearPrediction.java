package ConsumptionPrediction;

import helper.EForeCastPeriod;

public class LinearPrediction implements IConsumptionPredictionStrategy {

	@Override
	public double predictConsumption(ConsumptionData consumer, EForeCastPeriod period) {
		
		double powerInkW = consumer.getPowerinkW();
		double avgUsageInHours = consumer.getAvgUsageInHour();
		
		double predictedConsumption;
		
		switch (period) {
	        case DAY:
	            predictedConsumption = powerInkW * avgUsageInHours;
	            break;
	        case WEEK:
	            predictedConsumption = powerInkW * avgUsageInHours * 7;
	            break;
	        case MONTH:
	            predictedConsumption = powerInkW * avgUsageInHours * 30;
	            break;
	        case YEAR:
	            predictedConsumption = powerInkW * avgUsageInHours * 365;
	            break;
	        default:
	            predictedConsumption = 0.0; // Handle any other forecast period
		}
		

    return predictedConsumption;
    
	}

}
