package SolarPrediction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import helper.EForeCastPeriod;

public class HistoricSolarData {
	private Map<LocalDate, SolarData> historicData;
	private LocalDate currentDate;
	
	public HistoricSolarData() {
		CSVConverter dataExtractor = new CSVConverter();
		currentDate = LocalDate.now();
		List<SolarData> solarData = dataExtractor.convertToSolarData();
		
		for(var data:solarData) {
			historicData.put(data.getTime(), data);
		}
	}
	
	public List<SolarData> getTimeData(EForeCastPeriod period) {
		int amountDays = 0;
		
		switch (period) {
			case WEEK:
				amountDays = 7;
			case MONTH:
				amountDays = 30;
				break;
			case YEAR:
				amountDays = 365;
				break;
			default:
				amountDays = 1;
		}
		
		List<SolarData> timeData = new ArrayList<SolarData>();
		
		for(int i = 1; i <= amountDays; i++) {
			LocalDate date = currentDate.plusDays(i);
            SolarData solarData = historicData.get(date);

            if (solarData != null) {
                timeData.add(solarData);
            }
		}
		
		return timeData;
		
	}
	

}
