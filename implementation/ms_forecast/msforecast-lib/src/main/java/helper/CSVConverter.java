package helper;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.List;

import exceptions.CSVConverterException;
import solarDataStorage.MeasuredSolarData;
import solarDataStorage.SolarData;
import solarDataStorage.SolarInsolationData;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;

public class CSVConverter {
	//Reads csv files and returns List<SolarData>
	
	public List<SolarData> convertToSolarData() {
		String solarInsolationFile = "./SolarInsolationData.csv";
		String zamgDataFile = "./MeasuredZamgData.csv";
		List<SolarData> result = new ArrayList<SolarData>();
		
		try {
			BufferedReader reader = new BufferedReader(new FileReader(solarInsolationFile));
			
	        String headerLine = reader.readLine();

	        String dataLine;
	        while((dataLine = reader.readLine()) != null) {
	        	String[] values = dataLine.split(";");

		           
		        int day = Integer.parseInt(values[0]);
		        double incidentRadiation = Double.parseDouble(values[1]);
		        double horizontalRadiation = Double.parseDouble(values[2]);
		        double moduleRadiation = Double.parseDouble(values[3]);
		        LocalDate dataDate = LocalDate.ofYearDay(LocalDate.now().getYear(), day+1);
		       
		            
		        SolarData solarDayData = new SolarInsolationData(dataDate, horizontalRadiation, incidentRadiation, moduleRadiation);
		        result.add(solarDayData);
	        }
	            
	        if(result.isEmpty()) {
	        	throw new CSVConverterException("Couldn't convert csv file, resulting SolarData is empty!");
	        }

		} catch (Exception e) {
	            e.printStackTrace();
	    }
		
		try {
			BufferedReader reader = new BufferedReader(new FileReader(zamgDataFile));
			
	        String headerLine = reader.readLine();

	        String dataLine;
	        while((dataLine = reader.readLine()) != null) {
	        	String[] values = dataLine.split(";");

		        LocalDate date = LocalDate.parse(values[0].substring(0,10));
		        double sunRadiation = Double.parseDouble(values[1]);
		        double sunHours = Double.parseDouble(values[2]);
		            
		        SolarData solarDayData = new MeasuredSolarData(date, sunRadiation, sunHours);
		        result.add(solarDayData);
	        }
	            
	        if(result.isEmpty()) {
	        	throw new CSVConverterException("Couldn't convert csv file, resulting SolarData is empty!");
	        }

		} catch (Exception e) {
	            e.printStackTrace();
	    }

		return result;
	}
	
	

}
