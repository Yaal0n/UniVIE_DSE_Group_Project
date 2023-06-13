package Execution;

import cf.RequestMessage;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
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
import communication.ForeCastCallbackObject;
import communication.ForeCastNetworker;
import exceptions.InvalidForecastParameterException;

public class ForeCastExecutor {
//	private CommunicationFramework network;
	private static ExecutorService executor = Executors.newCachedThreadPool();
	//private static Logger logger = LoggerFactory.getLogger(ForeCastExecutor.class);
	
	
	public static void main(String[] args) {
		ForeCastNetworker networker = new ForeCastNetworker();
		
//		ConsumptionData consumer1 = new ElectricCarData();
//		ConsumptionData consumer2 = new HouseApplianceData();
//		ConsumptionData consumer3 = new HeatingData();
//		
//		IConsumptionPredictionStrategy strategy1 = new LinearPrediction();
//		IConsumptionPredictionStrategy strategy2 = new PlaneCurvePrediction();
//		IConsumptionPredictionStrategy strategy3 = new SineWavePrediction();
//		
//		MSForeCast forecaster1;
//		MSForeCast forecaster2;
//		MSForeCast forecaster3;
//		
//
//		try {
//			
//			forecaster1 = new MSForeCast(strategy1, EForeCastPeriod.DAY, consumer1);
//			forecaster2 = new MSForeCast(strategy2, EForeCastPeriod.MONTH, consumer3);
//			forecaster3 = new MSForeCast(strategy3, EForeCastPeriod.YEAR, consumer3);
//			
//			executor.submit(forecaster1);
//			executor.submit(forecaster2);
//			executor.submit(forecaster3);
//			
//			
//			executor.shutdown();
//		} catch (Exception e) {
//			//propagate exception through cf to MSProsumer
//		}
		
		
//		Thread t1 = new Thread(forecaster);
		
		//Execut
		
	}
	
//	public void calculateForeCast(EForeCastPeriod period, EPredictionType predType, SenderBroker sender, String requesterID) {
//		Optional<IConsumptionPredictionStrategy> consumerStrat = Optional.empty();
//		Optional<ISolarPredictionStrategy> solarStrat = Optional.empty();
//		Optional<ConsumptionData> consumer = Optional.empty();
//		MSForeCast forecaster = null;
//		
//		
//		switch (predType) {
//			case HEATING:
//				consumerStrat = Optional.of(new LinearPrediction()); 
//				consumer = Optional.of(new HeatingData());
//				break;
//			case SOLAR:
//				solarStrat = Optional.of(new HoltLinearPrediction());
//				break;
//			case ECAR:
//				consumerStrat = Optional.of(new SineWavePrediction());
//				consumer = Optional.of(new ElectricCarData());
//				break;
//			case HOUSEAPPLIANCE:
//				consumerStrat = Optional.of(new PlaneCurvePrediction());
//				consumer = Optional.of(new HouseApplianceData());
//				break;
//			default:
//				break;
//		}
//		
//		if(solarStrat.isPresent()) {
//			try {
//				forecaster = new MSForeCast(solarStrat.get(), period/*, requesterID*/);
//				executor.submit(forecaster);
//			} catch (InvalidForecastParameterException e) {
//				//propagate exception through cf
//				e.printStackTrace();
//			}
//			
//		} else {
//			try {
//				forecaster = new MSForeCast(consumerStrat.get(), period, consumer.get()/*, requesterID*/);
//				executor.submit(forecaster);
//			} catch (InvalidForecastParameterException e) {
//				//propagate exception through cf
//				e.printStackTrace();
//			}
//		}
//		
//		ParameterObject<Double,Float,String> params = new ParameterObject<Double,Float,String> (forecaster.getForeCast(), (float)0.0, requesterID);
//		
//		RequestMessage request = new RequestMessage(params, InstanceType.MSProsumer);
//		MSProsumerMethods methodName = MSProsumerMethods.receiveForecast;
//		request.setMethodName(methodName);
//		
//		Callback callback = new ForeCastCallbackObject();
//		sender.send(request,callback);
//		
//
////		return forecaster.getForeCast();
//	}
	
	public void calculateForeCast(RequestMessage request, SenderBroker sender) {
		Optional<IConsumptionPredictionStrategy> consumerStrat = Optional.empty();
		Optional<ISolarPredictionStrategy> solarStrat = Optional.empty();
		Optional<ConsumptionData> consumer = Optional.empty();
		MSForeCast forecaster = null;
		
		EPredictionType predType = (EPredictionType) request.getParameterObject().getParam1();
		String id = (String) request.getParameterObject().getParam2();
		String prosumerID = (String) request.getSenderInfo().getInstanceID();
		EForeCastPeriod period = EForeCastPeriod.MONTH;
		
		switch (predType) {
			case HEATING:
				consumerStrat = Optional.of(new LinearPrediction()); 
				consumer = Optional.of(new HeatingData());
				break;
			case SOLAR:
				solarStrat = Optional.of(new HoltLinearPrediction());
				break;
			case ECAR:
				consumerStrat = Optional.of(new SineWavePrediction());
				consumer = Optional.of(new ElectricCarData());
				break;
			case HOUSEAPPLIANCE:
				consumerStrat = Optional.of(new PlaneCurvePrediction());
				consumer = Optional.of(new HouseApplianceData());
				break;
			default:
				break;
		}
		
		if(solarStrat.isPresent()) {
			try {
				forecaster = new MSForeCast(solarStrat.get(), period/*, requesterID*/);
				executor.submit(forecaster);
			} catch (InvalidForecastParameterException e) {
				//propagate exception through cf
				e.printStackTrace();
			}
			
		} else {
			try {
				forecaster = new MSForeCast(consumerStrat.get(), period, consumer.get()/*, requesterID*/);
				executor.submit(forecaster);
			} catch (InvalidForecastParameterException e) {
				//propagate exception through cf
				e.printStackTrace();
			}
		}
		
		float result = (float) forecaster.getForeCast();
		
		ParameterObject<Float,String,String> params = new ParameterObject<Float,String,String> ((Float)result, id, prosumerID);
		
		RequestMessage response = new RequestMessage(params, InstanceType.MSProsumer);
        MSProsumerMethods methodName = MSProsumerMethods.receiveForecast;
        response.setMethodName(methodName);

        System.out.println("Forecast incoming request Param1: " + request.getParameterObject().getParam1() + "Param2: " + request.getParameterObject().getParam2() + " Ergebnis: " + result + ", Param3: " + request.getParameterObject().getParam3());
        Callback callback = new ForeCastCallbackObject();
        sender.send(response,callback);
        System.out.println("Successfully sent!");
		

//		return forecaster.getForeCast();
	}

}
