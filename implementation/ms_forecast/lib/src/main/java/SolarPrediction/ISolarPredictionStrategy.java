package SolarPrediction;

import helper.EForeCastPeriod;

public interface ISolarPredictionStrategy {
	private final static HistoricSolarData historyData;
	
	public float predictSolarEnergy(EForeCastPeriod timePeriod);
	

}
