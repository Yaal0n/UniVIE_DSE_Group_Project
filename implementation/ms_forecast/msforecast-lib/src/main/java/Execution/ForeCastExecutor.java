package Execution;

import cf.RequestMessage;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.slf4j.LoggerFactory;

import cf.Callback;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import cf.ParameterObject;
import cf.RequestMessage;
import ConsumptionPrediction.ElectricCarData;
import ConsumptionPrediction.HeatingData;
import ConsumptionPrediction.HouseApplianceData;
import ConsumptionPrediction.IConsumptionPredictionStrategy;
import ConsumptionPrediction.LinearPrediction;
import ConsumptionPrediction.PlaneCurvePrediction;
import ConsumptionPrediction.SineWavePrediction;
import ConsumptionPrediction.ConsumptionData;
import helper.EForeCastPeriod;
import main.EPredictionType;
import SolarPrediction.HoltLinearPrediction;
import SolarPrediction.ISolarPredictionStrategy;
import cf.InstanceType;
import cf.MSForecastMethods;
import cf.MSProsumerMethods;
import cf.SenderBroker;
import org.slf4j.Logger;
import communication.ForeCastCallbackObject;
import communication.ForeCastNetworker;
import exceptions.InvalidForecastParameterException;

public class ForeCastExecutor {
//	private CommunicationFramework network;
	private static ExecutorService executor = Executors.newCachedThreadPool();
	private static Logger logger = LoggerFactory.getLogger(ForeCastExecutor.class);
	
	
	public static void main(String[] args) {
		ForeCastNetworker networker = new ForeCastNetworker();
	}
	
	
	public void calculateForeCast(RequestMessage request, SenderBroker sender) {
		Optional<IConsumptionPredictionStrategy> consumerStrat = Optional.empty();
		Optional<ISolarPredictionStrategy> solarStrat = Optional.empty();
		Optional<ConsumptionData> consumer = Optional.empty();
		MSForeCast forecaster = null;
		
		EPredictionType predType = (EPredictionType) request.getParameterObject().getParam1();
		String prosumerID = (String) request.getParameterObject().getParam2();
		String instanceID = (String) request.getSenderInfo().getInstanceID();
		EForeCastPeriod period;
		
		switch (predType) {
			case HEATING:
				consumerStrat = Optional.of(new PlaneCurvePrediction()); 
				consumer = Optional.of(new HeatingData());
				period = EForeCastPeriod.YEAR;
				break;
			case SOLAR:
				solarStrat = Optional.of(new HoltLinearPrediction());
				period = EForeCastPeriod.DAY.getRandomPeriod();
				break;
			case ECAR:
				consumerStrat = Optional.of(new SineWavePrediction());
				consumer = Optional.of(new ElectricCarData());
				period = EForeCastPeriod.MONTH;
				break;
			case HOUSEAPPLIANCE:
				consumerStrat = Optional.of(new LinearPrediction());
				consumer = Optional.of(new HouseApplianceData());
				period = EForeCastPeriod.DAY;
				break;
			default:
				period = EForeCastPeriod.YEAR;
				break;
		}
		float result = (float) 0.6969;
		if(solarStrat.isPresent()) {
			try {
				forecaster = new MSForeCast(solarStrat.get(), period);
				executor.submit(forecaster);
			} catch (InvalidForecastParameterException e) {
				//propagate exception through cf
				e.printStackTrace();
			}
			
		} else {
			try {
				forecaster = new MSForeCast(consumerStrat.get(), period, consumer.get());
				executor.submit(forecaster);
				result = (float) forecaster.getForeCast();
//				fut.get();
			} catch (InvalidForecastParameterException e) {
				//propagate exception through cf
				e.printStackTrace();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
				
		sendForeCastToProsumer(result, sender, instanceID, prosumerID);
		
		logger.debug("Incoming request from Prosumer, Parameter1: " + request.getParameterObject().getParam1() + ", Parameter2: " + request.getParameterObject().getParam2() + ", Parameter 3: " + request.getParameterObject().getParam3());
		

	}
	
	private void sendForeCastToProsumer(float forecast, SenderBroker sender, String instanceID, String prosumerID) {
		ParameterObject<Float,String,String> params = new ParameterObject<Float,String,String> ((Float)forecast, instanceID, prosumerID);
		
		RequestMessage response = new RequestMessage(params, InstanceType.MSProsumer);
        MSProsumerMethods methodName = MSProsumerMethods.receiveForecast;
        response.setMethodName(methodName);

        
        Callback callback = new ForeCastCallbackObject();
        sender.send(response,callback);
        logger.debug("Forecast reply sent! Calculated forecast value: " + forecast + " for prosumerID: " + prosumerID + ", instanceID: " + instanceID);
		
	}

}
