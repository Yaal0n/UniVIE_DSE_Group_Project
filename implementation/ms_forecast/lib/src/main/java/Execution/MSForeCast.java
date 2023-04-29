package Execution;

import java.util.Optional;

import helper.EForeCastPeriod;

public class MSForeCast implements Runnable {
	private Optional<ISolarPredictionStrategy> solarPredictor;
	private Optional<IConsumptionPredictionStrategy> consumptionPredictor;
	private Optional<ConsumptionData> consumer;
	private EForeCastPeriod foreCastPeriod;
	private float forecastedValue;

	
	public MSForeCast(ISolarPredictionStrategy predictor, EForeCastPeriod period) {}
	
	public MSForeCast(IConsumptionPredictionStrategy predictor, EForeCastPeriod period, ConsumptionData consumer) {}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub

	}
	
	public float getForeCast()

}
