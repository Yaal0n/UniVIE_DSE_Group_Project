package SolarPrediction;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Execution.MSForeCast;
import helper.EForeCastPeriod;
import solarDataStorage.HistoricSolarData;
import solarDataStorage.SolarData;

public class HoltWinterPrediction implements ISolarPredictionStrategy {
	private double alpha = 0.8; //Smoothing factor for level
	private double beta = 0.2; //Smoothing factor for trend
	private double dampingFactor = 0.9; //dampens impact of previous trend and ensures that forecast value doesn't get exaggerated but rather converges to a value, the longer the forecast period is
	private double previousLevel;
	private double previousTrend;
	private double level;
	private double trend;
	private List<SolarData> seasonality
	private HistoricSolarData historicData; // = new HistoricSolarData();
	private List<SolarData> solarData;
	private static Logger logger = LoggerFactory.getLogger(HoltWinterPrediction.class);

	public HoltWinterPrediction(HistoricSolarData history) {
		historicData = history;
	}
	
	@Override
	public double predictSolarEnergy(EForeCastPeriod timePeriod) {
		// TODO Auto-generated method stub
		return 9.99;
	}

	@Override
	public void initialize(EForeCastPeriod timePeriod) {
		solarData = historicData.getTimeData(timePeriod);
		previousLevel = calculateInitialLevel();
		previousTrend = calculateInitialTrend();
		level = previousLevel;
		trend = previousTrend;
		
        int dataSize = data.size();
        double initialLevel = calculateInitialLevel(dataSize);
        double initialTrend = calculateInitialTrend(dataSize);
        double[] initialSeasonality = calculateInitialSeasonality(dataSize);

        for (int i = 0; i < dataSize; i++) {
            level.add(initialLevel);
            trend.add(initialTrend);
            seasonality.add(initialSeasonality[i % seasonLength]);
        }
		
	}

}
