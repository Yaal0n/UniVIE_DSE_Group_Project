package solarDataStorage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Execution.MSForeCast;
import helper.CSVConverter;
import helper.EForeCastPeriod;

public class HistoricSolarData {
	private Map<LocalDate, List<SolarData>> historicData;
	private LocalDate currentDate;
	private static Logger logger = LoggerFactory.getLogger(HistoricSolarData.class);
	
	public HistoricSolarData() {
		historicData = new HashMap<LocalDate, List<SolarData>>();
		CSVConverter dataExtractor = new CSVConverter();
		currentDate = LocalDate.now();
		List<SolarData> solarData = dataExtractor.convertToSolarData();
		
		logger.debug("Converted csv size: " + solarData.size());
		
		for(var data:solarData) {
			LocalDate day = data.getTime();
			
			if (historicData.containsKey(day)) {
				historicData.get(day).add(data);
			} else {
				List<SolarData> dayData = new ArrayList<SolarData>();
				dayData.add(data);
				historicData.put(day, dayData);
//				logger.debug("Added new date to historicSolarData: " + day);
			}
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
			
			LocalDate lastDate = LocalDate.of(2023, 12, 31);
	            
			if(lastDate.isBefore(date)) {
				date = lastDate;
			}
			
            List<SolarData>dayData = historicData.get(date);
            
           
            
            logger.debug("Date in historicData? " + date);
            
            for(var data:dayData) {
            	timeData.add(data);
            }
		}
		
		return timeData;
		
	}
	

}
