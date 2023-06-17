package SolarPrediction;

import helper.EForeCastPeriod;

public interface ISolarPredictionStrategy {
	public static final HistoricSolarData historyData = new HistoricSolarData();
	
	public double predictSolarEnergy(EForeCastPeriod timePeriod);

	public void initialize(EForeCastPeriod timePeriod);
	
}
