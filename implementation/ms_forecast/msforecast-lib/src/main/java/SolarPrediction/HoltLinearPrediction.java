package SolarPrediction;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Execution.MSForeCast;
import helper.EForeCastPeriod;
import solarDataStorage.HistoricSolarData;
import solarDataStorage.SolarData;

//TAKEN FROM https://otexts.com/fpp2/holt.html
public class HoltLinearPrediction implements ISolarPredictionStrategy {
	private double alpha = 0.8; //Smoothing factor for level
	private double beta = 0.2; //Smoothing factor for trend
	private double dampingFactor = 0.9; //dampens impact of previous trend and ensures that forecast value doesn't get exaggerated but rather converges to a value, the longer the forecast period is
	private double previousLevel;
	private double previousTrend;
	private double level;
	private double trend;
	private HistoricSolarData historicData; // = new HistoricSolarData();
	private List<SolarData> solarData;
	private static Logger logger = LoggerFactory.getLogger(HoltLinearPrediction.class);
	
	public HoltLinearPrediction(HistoricSolarData history) {
		historicData = history;
	}

	@Override
	public double predictSolarEnergy(EForeCastPeriod timePeriod) {
		train();
		logger.debug("Solar forecast: " + getForecast());
		return getForecast()/24;
	}
	
	@Override
	public void initialize(EForeCastPeriod timePeriod) {
		solarData = historicData.getTimeData(timePeriod);
		previousLevel = calculateInitialLevel();
		previousTrend = calculateInitialTrend();
		level = previousLevel;
		trend = previousTrend;
	}

	private void train() {
		int dataSize = solarData.size();
	    SolarData[] data = solarData.toArray(new SolarData[0]);

	    for (int i = 1; i < dataSize; i++) {
	    	previousLevel = level;
	        previousTrend = trend;
	        level = alpha * data[i].getSunRadiation() + (1 - alpha) * (previousLevel + previousTrend);
	        trend = beta * (level - previousLevel) + (1 - beta) * previousTrend * dampingFactor;
	    }
	}
	
	private double calculateInitialLevel() {
		double radiationSum = 0;
		double averageRadiation = 0;
		
		for(var dayData:solarData) {
			radiationSum += dayData.getSunRadiation();
		}
		
		averageRadiation = radiationSum/solarData.size();
		
		return averageRadiation;
	}

	private double getForecast() {
		logger.debug("holtlinear level: " + level + ", trend: " + trend + ", damping: " + dampingFactor);
		return Math.abs(level + dampingFactor*trend);
	}

	private double calculateInitialTrend() {
        double radiationSum = 0;
        int n = solarData.size();
        SolarData[] data = solarData.toArray(new SolarData[0]);

        for (int i = 0; i < n - 1; i++) {
            radiationSum += data[i + 1].getSunRadiation() - data[i].getSunRadiation();
        }

        return radiationSum / (n - 1);
    }



}
