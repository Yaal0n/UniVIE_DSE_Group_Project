package consumptionPredictionStrategies;

import consumerData.ConsumptionData;
import helper.EForeCastPeriod;

public interface IConsumptionPredictionStrategy {
	
	public double predictConsumption(ConsumptionData consumer, EForeCastPeriod period);

}
