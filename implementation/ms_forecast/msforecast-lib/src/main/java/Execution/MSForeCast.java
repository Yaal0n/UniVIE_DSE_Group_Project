package Execution;

import java.time.Period;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

import ConsumptionPrediction.ConsumptionData;
import ConsumptionPrediction.IConsumptionPredictionStrategy;

import SolarPrediction.ISolarPredictionStrategy;
import exceptions.InvalidForecastParameterException;
import helper.EForeCastPeriod;

public class MSForeCast implements Runnable {
	private static Logger logger = LoggerFactory.getLogger(MSForeCast.class);
//	private String requesterID;
	private Optional<ISolarPredictionStrategy> solarPredictor;
	private Optional<IConsumptionPredictionStrategy> consumptionPredictor;
	private Optional<ConsumptionData> consumer;
	private EForeCastPeriod foreCastPeriod;
	private double forecastedValue;
	private boolean isForecastReady = false;


	
	public MSForeCast(ISolarPredictionStrategy predictor, EForeCastPeriod period /*String requestSenderID*/) throws InvalidForecastParameterException {
		
		if(predictor == null) {
			//logger.error("Given consumer or consumption-forecast strategy is null!");
			throw new InvalidForecastParameterException("Given consumer or consumption-forecast strategy is null!");
		}
		
//		requesterID = requestSenderID;
		solarPredictor = Optional.of(predictor);
		consumptionPredictor = Optional.empty();
		consumer = null;
		foreCastPeriod = period;
		forecastedValue = 0.6969;
	}
	
	public MSForeCast(IConsumptionPredictionStrategy predictor, EForeCastPeriod period, ConsumptionData consumer/*, String requestSenderID*/) throws InvalidForecastParameterException {
		
		if(predictor == null || consumer == null) {
			//logger.error("Given consumer or consumption-forecast strategy is null!");
			throw new InvalidForecastParameterException("Given consumer or consumption-forecast strategy is null!");
		}
		
//		requesterID = requestSenderID;
		solarPredictor = Optional.empty();
		consumptionPredictor = Optional.of(predictor);
		this.consumer = Optional.of(consumer);
		foreCastPeriod = period;
		forecastedValue = 0;
		
		if(consumptionPredictor.isEmpty()) {
			logger.error("Setting consumption-strategy gone wrong!");
			//exception werfen
		}
		
	}
	
	@Override
	public void run() {
		//logger.debug("Started MSForeCast thread");
		synchronized (this) {
			if(this.solarPredictor.isPresent()) {
				//logger.debug("Calculating solar forecast");
				forecastedValue = solarPredictor.get().predictSolarEnergy(foreCastPeriod);
				logger.debug("Solar prediction: " + forecastedValue);
				isForecastReady = true;
				notifyAll();
			} 
			
			if(this.consumptionPredictor.isPresent()) {
				//logger.debug("Calculating consumption forecast");
				forecastedValue = consumptionPredictor.get().predictConsumption(consumer.get(), foreCastPeriod);
				logger.debug(foreCastPeriod +" Consumption prediction for "+ consumer.get().getClass() + ": " + forecastedValue);
				isForecastReady = true;
				notifyAll();
			}
	
		}
	}
	
	public synchronized double getForeCast() throws InterruptedException {
		while(!isForecastReady) {
			wait();
		}
        return forecastedValue;
	}

}
