package SolarPrediction;

import java.time.LocalDate;

public class SolarInsolationData extends SolarData {

	public SolarInsolationData(LocalDate date, double horizontal, double incident, double module) {
		super(date, horizontal, incident, module);
	}


}
