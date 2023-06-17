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
	            predictedConsumption = powerInkW * avgUsageInHours * Math.sqrt(1); // Plane curve with 24-hour period
	            break;
	        case WEEK:
	            predictedConsumption = powerInkW * avgUsageInHours * Math.sqrt(7); // Plane curve with 7-day period
	            break;
	        case MONTH:
	            predictedConsumption = powerInkW * avgUsageInHours * Math.sqrt(30); // Plane curve with 30-day period
	            break;
	        case YEAR:
	            predictedConsumption = powerInkW * avgUsageInHours * Math.sqrt(365); // Plane curve with 365-day period
	            break;
	        default:
	            predictedConsumption = 0.0; 
	    }
	    
	    predictedConsumption = predictedConsumption/period.getAmountDays()/24;
	    
	    return predictedConsumption;
	}

}
