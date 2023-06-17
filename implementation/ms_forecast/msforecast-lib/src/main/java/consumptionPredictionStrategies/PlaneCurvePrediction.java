package consumptionPredictionStrategies;

import consumerData.ConsumptionData;
import helper.EForeCastPeriod;

public class PlaneCurvePrediction implements IConsumptionPredictionStrategy {

	@Override
	public double predictConsumption(ConsumptionData consumer, EForeCastPeriod period) {
		
	    double powerInkW = consumer.getPowerinkW();
	    double avgUsageInHours = consumer.getAvgUsageInHour();

	    double predictedConsumption;
	    
	    switch (period) {
	    	case DAY:
	            predictedConsumption = powerInkW * avgUsageInHours * Math.sqrt(24); // Plane curve with 24-hour period
	            break;
	        case WEEK:
	            predictedConsumption = powerInkW * avgUsageInHours * Math.sqrt(7 * 24); // Plane curve with 7-day period
	            break;
	        case MONTH:
	            predictedConsumption = powerInkW * avgUsageInHours * Math.sqrt(30 * 24); // Plane curve with 30-day period
	            break;
	        case YEAR:
	            predictedConsumption = powerInkW * avgUsageInHours * Math.sqrt(365 * 24); // Plane curve with 365-day period
	            break;
	        default:
	            predictedConsumption = 0.0; // Handle any other forecast period
	    }
	    
	    predictedConsumption = predictedConsumption/period.getAmountDays()/24;
	    
	    return predictedConsumption;
	}

}
