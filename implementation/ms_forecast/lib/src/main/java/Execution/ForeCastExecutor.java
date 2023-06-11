package Execution;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ConsumptionPrediction.ElectricCarData;
import ConsumptionPrediction.HeatingData;
import ConsumptionPrediction.HouseApplianceData;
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
	private static Logger logger = LoggerFactory.getLogger(ForeCastExecutor.class);

	public static void main(String[] args) {
		executor = Executors.newCachedThreadPool();
		ConsumptionData consumer1 = new ElectricCarData();
		ConsumptionData consumer2 = new HouseApplianceData();
		ConsumptionData consumer3 = new HeatingData();
		
		IConsumptionPredictionStrategy strategy1 = new LinearPrediction();
		IConsumptionPredictionStrategy strategy2 = new PlaneCurvePrediction();
		IConsumptionPredictionStrategy strategy3 = new SineWavePrediction();
		
		MSForeCast forecaster1;
		MSForeCast forecaster2;
		MSForeCast forecaster3;
		

		try {
			System.out.println("Kummts do her 2");
			forecaster1 = new MSForeCast(strategy1, EForeCastPeriod.DAY, consumer1);
			forecaster2 = new MSForeCast(strategy2, EForeCastPeriod.MONTH, consumer3);
			forecaster3 = new MSForeCast(strategy3, EForeCastPeriod.YEAR, consumer3);
			
			System.out.println("Kummts do her 3");
			executor.submit(forecaster1);
			executor.submit(forecaster2);
			executor.submit(forecaster3);
			
			
			executor.shutdown();
		} catch (Exception e) {
			//propagate exception through cf to MSProsumer
		}
		
		
//		Thread t1 = new Thread(forecaster);
		
		//Execut
		
	}
	
	public float calculateForeCast(EForeCastPeriod period, EPredictionType predType) {}

}
