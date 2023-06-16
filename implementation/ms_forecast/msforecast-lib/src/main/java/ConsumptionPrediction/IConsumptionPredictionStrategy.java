package ConsumptionPrediction;

import helper.EForeCastPeriod;

public interface IConsumptionPredictionStrategy {
	
	public double predictConsumption(ConsumptionData consumer, EForeCastPeriod period);

}
