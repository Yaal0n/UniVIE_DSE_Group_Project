package Execution;


import java.util.Optional;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.slf4j.LoggerFactory;

import helper.EForeCastPeriod;
import messageData.EPredictionType;
import messages.RequestMessage;
import methodTypes.MSProsumerMethods;
import sender.SenderBroker;
import solarDataStorage.HistoricSolarData;
import SolarPrediction.HoltLinearPrediction;
import SolarPrediction.HoltWinterPrediction;
import SolarPrediction.ISolarPredictionStrategy;
import SolarPrediction.SimpleLevelPrediction;

import org.slf4j.Logger;
import communication.ForeCastCallbackObject;
import communication.ForeCastNetworker;
import consumerData.ConsumptionData;
import consumerData.ElectricCarData;
import consumerData.HeatingData;
import consumerData.HouseApplianceData;
import consumptionPredictionStrategies.IConsumptionPredictionStrategy;
import consumptionPredictionStrategies.LinearPrediction;
import consumptionPredictionStrategies.PlaneCurvePrediction;
import consumptionPredictionStrategies.SineWavePrediction;
import exceptions.InvalidForecastParameterException;
import models.InstanceType;
import models.ParameterObject;
import sender.Callback;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;


public class ForeCastExecutor {
//	private CommunicationFramework network;
	private static ExecutorService executor = Executors.newCachedThreadPool();
	private static Logger logger = LoggerFactory.getLogger(ForeCastExecutor.class);
	private static Map<EPredictionType, ConsumptionData> consumers = new HashMap<EPredictionType, ConsumptionData>();
	private static List<ISolarPredictionStrategy> solarStrats = new ArrayList<ISolarPredictionStrategy>();
	private static Random random = new Random();
	
	public static void main(String[] args) {
		ForeCastNetworker networker = new ForeCastNetworker();
		
		ConsumptionData eCar = new ElectricCarData();
		ConsumptionData heating = new HeatingData();
		ConsumptionData appliances = new HouseApplianceData();
		
		consumers.put(EPredictionType.ECAR, eCar);
		consumers.put(EPredictionType.HEATING, heating);
		consumers.put(EPredictionType.HOUSEAPPLIANCE, appliances);
		
		HistoricSolarData historicData = new HistoricSolarData();
		
		ISolarPredictionStrategy holtLinear = new HoltLinearPrediction(historicData);
		ISolarPredictionStrategy simpleLevel = new SimpleLevelPrediction(historicData);
//		ISolarPredictionStrategy holtWinter = new HoltWinterPrediction();
		
		solarStrats.add(holtLinear);
		solarStrats.add(simpleLevel);
//		solarStrats.add(holtWinter);
		
//		holtLinear.initialize();
	}
	
	
	public void calculateForeCast(RequestMessage request, SenderBroker sender) {
		Optional<IConsumptionPredictionStrategy> consumerStrat = Optional.empty();
		Optional<ISolarPredictionStrategy> solarStrat = Optional.empty();
		Optional<ConsumptionData> consumer = Optional.empty();
		MSForeCast forecaster = null;
		
		EPredictionType predType = (EPredictionType) request.getParameterObject().getParam1();
		String prosumerID = (String) request.getParameterObject().getParam2();
		String instanceID = (String) request.getSenderInfo().getInstanceID();
		EForeCastPeriod period = EForeCastPeriod.DAY.getRandomPeriod();
		
		if(predType == EPredictionType.SOLAR) {
			int randomStrat = random.nextInt(solarStrats.size());
			solarStrat = Optional.of(solarStrats.get(randomStrat));
			solarStrat.get().initialize(period);
		} else {
			consumer = Optional.of(consumers.get(predType));
			consumerStrat = Optional.of(getCorrectStrat(predType));
		}

		
//		switch (predType) {
//			case HEATING:
//				consumerStrat = Optional.of(new PlaneCurvePrediction()); 
//				consumer = Optional.of(new HeatingData());
//				period = EForeCastPeriod.YEAR;
//				break;
//			case SOLAR:
//				solarStrat = Optional.of(new HoltLinearPrediction());
//				period = EForeCastPeriod.DAY.getRandomPeriod();
//				break;
//			case ECAR:
//				consumerStrat = Optional.of(new SineWavePrediction());
//				consumer = Optional.of(new ElectricCarData());
//				period = EForeCastPeriod.MONTH;
//				break;
//			case HOUSEAPPLIANCE:
//				consumerStrat = Optional.of(new LinearPrediction());
//				consumer = Optional.of(new HouseApplianceData());
//				period = EForeCastPeriod.DAY;
//				break;
//			default:
//				period = EForeCastPeriod.YEAR;
//				break;
//		}
		float result = (float) 0.6969;
		if(solarStrat.isPresent()) {
			try {
				forecaster = new MSForeCast(solarStrat.get(), period);
				Future fut = executor.submit(forecaster);
				result = (float) forecaster.getForeCast();
				fut.get();
				System.out.println("Kummts do her 1");
			} catch (InvalidForecastParameterException | InterruptedException | ExecutionException e) {
				//propagate exception through cf
				e.printStackTrace();
			}
		} else {
			try {
				forecaster = new MSForeCast(consumerStrat.get(), period, consumer.get());
				Future fut = executor.submit(forecaster);
				result = (float) forecaster.getForeCast();
				fut.get();
				System.out.println("Kummts do her 2");
			} catch (InvalidForecastParameterException | InterruptedException | ExecutionException e) {
				//propagate exception through cf
				e.printStackTrace();
			}
		}
		
		System.out.println("Kummts do her");
				
		sendForeCastToProsumer(result, sender, instanceID, prosumerID);
		
		logger.debug("Incoming request from Prosumer, Parameter1: " + request.getParameterObject().getParam1() + ", Parameter2: " + request.getParameterObject().getParam2() + ", Parameter 3: " + request.getParameterObject().getParam3());
		

	}
	
	private IConsumptionPredictionStrategy getCorrectStrat(EPredictionType consumerType) {
		IConsumptionPredictionStrategy consumerStrat;
		
		switch (consumerType) {
		case HEATING:
			consumerStrat = new PlaneCurvePrediction(); 
			break;
		case ECAR:
			consumerStrat = new SineWavePrediction();
			break;
		case HOUSEAPPLIANCE:
			consumerStrat = new LinearPrediction();
			break;
		default:
			consumerStrat = new LinearPrediction();
			break;
		}
		
		return consumerStrat;
	}


	private void sendForeCastToProsumer(float forecast, SenderBroker sender, String instanceID, String prosumerID) {
		ParameterObject<Float,String,String> params = new ParameterObject<Float,String,String> ((Float)forecast, instanceID, prosumerID);
		
		RequestMessage response = new RequestMessage(params, InstanceType.MSProsumer);
        MSProsumerMethods methodName = MSProsumerMethods.receiveForecast;
        response.setMethodName(methodName);

        while(!sender.checkIfInstanceWithIDisOnline(instanceID));
        
        Callback callback = new ForeCastCallbackObject();
        sender.send(response,callback);
        logger.debug("Forecast reply sent! Calculated forecast value: " + forecast + " for prosumerID: " + prosumerID + ", instanceID: " + instanceID);
		
	}

}
