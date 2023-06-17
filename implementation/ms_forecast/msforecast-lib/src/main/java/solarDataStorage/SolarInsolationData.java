package solarDataStorage;

import java.time.LocalDate;

public class SolarInsolationData extends SolarData {
	private double horizontalRadiation;
	private double incidentRadiation;
	private double moduleRadiation;
	
	public SolarInsolationData(LocalDate date, double horizontal, double incident, double module) {
		super(date, calculateAverageRadiation(horizontal, incident, module));
		
		horizontalRadiation = horizontal;
		incidentRadiation = incident;
		moduleRadiation = module;
	}
	
	private static double calculateAverageRadiation(double horizontal, double incident, double module) {
		return (horizontal + incident + module)/3;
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
