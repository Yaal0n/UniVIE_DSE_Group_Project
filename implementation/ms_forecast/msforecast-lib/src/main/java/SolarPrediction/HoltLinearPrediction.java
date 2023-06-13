package SolarPrediction;

import helper.EForeCastPeriod;

public class HoltLinearPrediction implements ISolarPredictionStrategy {

	@Override
	public double predictSolarEnergy(EForeCastPeriod timePeriod) {
		return 9.99;
	}

}
