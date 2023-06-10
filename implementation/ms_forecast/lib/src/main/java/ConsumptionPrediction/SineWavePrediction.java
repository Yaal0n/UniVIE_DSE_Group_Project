package ConsumptionPrediction;

import helper.EForeCastPeriod;

public class SineWavePrediction implements IConsumptionPredictionStrategy {

	@Override
	public double predictConsumption(ConsumptionData consumer, EForeCastPeriod period) {
		double powerInkw = consumer.getPowerinkW();
		double avgUsageInHours = consumer.getAvgUsageInHour();
		
		 double predictedConsumption;
		 
	     switch (period) {
	     	case DAY:
	     		predictedConsumption = powerInkw * avgUsageInHours * Math.sin(Math.PI / 24); // 24 = amount of hours in day equals frequency
	     	case WEEK:
	     		predictedConsumption = powerInkw * avgUsageInHours * 7 * Math.sin(Math.PI / 168); //same as day
	            break;
	     	case MONTH:
	     		predictedConsumption = powerInkw * avgUsageInHours * 30 * Math.sin(Math.PI / 672); // same as week
	            break;
	     	case YEAR:
	     		predictedConsumption = powerInkw * avgUsageInHours * 365 * Math.sin(Math.PI / 8064); // same as month
	            break;
	     	default:
	     		predictedConsumption = 0.0;
	        }

	        return predictedConsumption;
	}

}
