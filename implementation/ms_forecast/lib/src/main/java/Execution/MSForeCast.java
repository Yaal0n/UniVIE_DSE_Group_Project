package Execution;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ConsumptionPrediction.ConsumptionData;
import ConsumptionPrediction.IConsumptionPredictionStrategy;

import SolarPrediction.ISolarPredictionStrategy;
import exceptions.InvalidForecastParameterException;
import helper.EForeCastPeriod;

public class MSForeCast implements Runnable {
	private static Logger logger = LoggerFactory.getLogger(MSForeCast.class);
	private Optional<ISolarPredictionStrategy> solarPredictor;
	private Optional<IConsumptionPredictionStrategy> consumptionPredictor;
	private Optional<ConsumptionData> consumer;
	private EForeCastPeriod foreCastPeriod;
	private double forecastedValue;

	
	public MSForeCast(ISolarPredictionStrategy predictor, EForeCastPeriod period) throws InvalidForecastParameterException {
		
		if(predictor == null) {
			logger.error("Given consumer or consumption-forecast strategy is null!");
			throw new InvalidForecastParameterException("Given consumer or consumption-forecast strategy is null!");
		}
		
		solarPredictor = Optional.of(predictor);
		foreCastPeriod = period;
		forecastedValue = 0;
	}
	
	public MSForeCast(IConsumptionPredictionStrategy predictor, EForeCastPeriod period, ConsumptionData consumer) throws InvalidForecastParameterException {
		
		if(predictor == null || consumer == null) {
			logger.error("Given consumer or consumption-forecast strategy is null!");
			throw new InvalidForecastParameterException("Given consumer or consumption-forecast strategy is null!");
		}
		
		consumptionPredictor = Optional.of(predictor);
		this.consumer = Optional.of(consumer);
		foreCastPeriod = period;
		forecastedValue = 0;
	}
	
	@Override
	public void run() {
		if(solarPredictor.isPresent()) {
			forecastedValue = solarPredictor.get().predictSolarEnergy(foreCastPeriod);
		} else if(consumptionPredictor.isPresent()) {
			forecastedValue = consumptionPredictor.get().predictConsumption(consumer.get(), foreCastPeriod);
		}
	}
	
	public double getForeCast() {
		return forecastedValue;
	}

}
