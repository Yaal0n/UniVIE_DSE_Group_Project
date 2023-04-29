package SolarPrediction;

import java.time.LocalDate;
import java.util.List;

public class HistoricSolarData {
	private List<SolarData> historicData;
	
	public HistoricSolarData() {}
	
	public List<SolarData> getDayData();
	
	public List<SolarData> getWeekData();
	
	public List<SolarData> getMonthData();
	
	public List<SolarData> getYearData();
	
	private LocalDate getToday() {}

}
