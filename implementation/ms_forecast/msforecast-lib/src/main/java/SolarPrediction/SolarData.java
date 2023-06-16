package SolarPrediction;

import java.time.LocalDate;

public abstract class SolarData {
	private LocalDate time;
	private double avgSunRadiation;
	private double horizontalRadiation;
	private double incidentRadiation;
	private double moduleRadiation;
	
	
	public SolarData(LocalDate date, double horizontal, double incident, double module) {
		time = date;
		horizontalRadiation = horizontal;
		incidentRadiation = incident;
		moduleRadiation = module;
		avgSunRadiation = (horizontalRadiation + incidentRadiation + moduleRadiation)/3;
	}

	public LocalDate getTime() {
		return time;
	}

	public double getAvgSunRadiation() {
		return avgSunRadiation;
	}

	public double getHorizontalRadiation() {
		return horizontalRadiation;
	}

	public double getIncidentRadiation() {
		return incidentRadiation;
	}

	public double getModuleRadiation() {
		return moduleRadiation;
	}

	

}
