package SolarPrediction;

import helper.EForeCastPeriod;

public interface ISolarPredictionStrategy {
	public static final HistoricSolarData historyData = new HistoricSolarData();
	
	public float predictSolarEnergy(EForeCastPeriod timePeriod);
	

}
