package Execution;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ConsumptionPrediction.ElectricCarData;
import ConsumptionPrediction.IConsumptionPredictionStrategy;
import ConsumptionPrediction.LinearPrediction;
import ConsumptionPrediction.PlaneCurvePrediction;
import ConsumptionPrediction.SineWavePrediction;
import ConsumptionPrediction.ConsumptionData;
import helper.EForeCastPeriod;
import helper.EPredictionType;

public class ForeCastExecutor {
//	private CommunicationFramework network;
	private static ExecutorService executor;

	public static void main(String[] args) {
		executor = Executors.newCachedThreadPool();
		ConsumptionData consumer = new ElectricCarData();
		IConsumptionPredictionStrategy strategy1 = new LinearPrediction();
		IConsumptionPredictionStrategy strategy2 = new PlaneCurvePrediction();
		IConsumptionPredictionStrategy strategy3 = new SineWavePrediction();
		
		MSForeCast forecaster1;
		MSForeCast forecaster2;
		MSForeCast forecaster3;
		

		try {
			forecaster1 = new MSForeCast(strategy1, EForeCastPeriod.DAY, consumer);
			forecaster1 = new MSForeCast(strategy1, EForeCastPeriod.MONTH, consumer);
			forecaster1 = new MSForeCast(strategy1, EForeCastPeriod.MONTH, consumer);
			
		} catch (Exception e) {
			//propagate exception through cf to MSProsumer
		}
		
		if(executor.submit(forecaster1) == null) {
			
		}
		
//		Thread t1 = new Thread(forecaster);
		
		//Execut
		
	}
	
	public float calculateForeCast(EForeCastPeriod period, EPredictionType predType) {}

}
