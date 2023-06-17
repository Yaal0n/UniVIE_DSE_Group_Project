package consumptionPredictionStrategies;

import consumerData.ConsumptionData;
import helper.EForeCastPeriod;

public class SineWavePrediction implements IConsumptionPredictionStrategy {

	@Override
	public double predictConsumption(ConsumptionData consumer, EForeCastPeriod period) {
		double powerInkw = consumer.getPowerinkW();
		double avgUsageInHours = consumer.getAvgUsageInHour();
		double predictedConsumption = powerInkw * Math.sin((2*Math.PI)/avgUsageInHours);
		 
		switch (period) {
	    	case WEEK:
	    		predictedConsumption *= 7; //same as day
	            break;
	     	case MONTH:
	     		predictedConsumption *= 30; // same as week
	            break;
	     	case YEAR:
	     		predictedConsumption *= 365; // same as month
	     		break;
	     	default:
	     		break;
		}

		predictedConsumption = predictedConsumption/period.getAmountDays()/24;
	    
		return predictedConsumption;
	}

}
