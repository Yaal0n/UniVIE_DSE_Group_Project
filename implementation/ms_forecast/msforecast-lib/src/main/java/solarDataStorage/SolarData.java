package solarDataStorage;

import java.time.LocalDate;

public abstract class SolarData {
	private LocalDate time;
	private double sunRadiation;
	
	
	public SolarData(LocalDate date, double radiation) {
		time = date;
		sunRadiation = radiation;
	}

	public LocalDate getTime() {
		return time;
	}

	public double getSunRadiation() {
		return sunRadiation;
	}
}
