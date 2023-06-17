package SolarPrediction;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Execution.ForeCastExecutor;
import helper.EForeCastPeriod;
import solarDataStorage.HistoricSolarData;
import solarDataStorage.SolarData;

//TAKEN FROM https://otexts.com/fpp2/ses.html
public class SimpleLevelPrediction implements ISolarPredictionStrategy {
	private HistoricSolarData historicData;
	private List<SolarData> solarData;
	private double smoothingFactor = 0.3;
	private double initialLevel;
	private static Logger logger = LoggerFactory.getLogger(SimpleLevelPrediction.class);
	
	public SimpleLevelPrediction(HistoricSolarData history) {
		historicData = history;
	}
	
	@Override
	public double predictSolarEnergy(EForeCastPeriod timePeriod) {
		int dataSetSize = solarData.size();
		double forecastedValue = smoothingFactor * solarData.get(dataSetSize-1).getSunRadiation() + (1 - smoothingFactor) * initialLevel; 
		
		logger.debug("SolarData smoothing: " + solarData.get(dataSetSize-1).getTime());
		
		return forecastedValue/24;
	}

	@Override
	public void initialize(EForeCastPeriod timePeriod) {
		solarData = historicData.getTimeData(timePeriod);
		initialLevel = calculateInitialLevel();
	}

	private double calculateInitialLevel() {
		double average = 0;
		double sum = 0;
		
		for(var data:solarData) {
			sum += data.getSunRadiation();
		}
		
		average = sum/solarData.size();
		
		return average;
	}
}
