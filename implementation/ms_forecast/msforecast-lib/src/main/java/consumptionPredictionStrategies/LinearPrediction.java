package consumptionPredictionStrategies;

import consumerData.ConsumptionData;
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
		
		predictedConsumption = predictedConsumption/period.getAmountDays()/24; //MS Prosumer only needs value of 1 minute, it's 60 in this case now. Instead of hardcoding it I insisted on using EForeCastPeriod for extendability
		
		return predictedConsumption;
    
	}

}
