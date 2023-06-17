package solarDataStorage;

import java.time.LocalDate;

public class MeasuredSolarData extends SolarData {
	private static double jouleConversionFactor = 3600000;
	private static double cmToMConversionFactor = 10000;
	
	//MeasuredSolarData represents the data from ZAMG measuring stations, sunRadiation is in Joules/cm2 and needs to be converted to kWh/m2 to match SolarInsolationData
	
	public MeasuredSolarData(LocalDate date, double sunRadiation, double sunHours) {
		super(date, calculateSunRadiation(sunRadiation, sunHours));
	
	}
	
	private static double calculateSunRadiation(double radiation, double hours) { //converts measured sunRadiation to kWh and calculates the total radiation of day
		return (radiation/jouleConversionFactor/cmToMConversionFactor)*hours; 
	}


}
