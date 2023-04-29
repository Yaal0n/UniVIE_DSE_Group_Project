package ConsumptionPrediction;

import helper.EForeCastPeriod;

public interface IConsumptionPredictionStrategy {
	
	public float predictConsumption(ConsumptionData consumer, EForeCastPeriod period);

}
