package SolarPrediction;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.List;

import exceptions.CSVConverterException;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;

public class CSVConverter {
	//Reads csv files and returns List<SolarData>
	
	public List<SolarData> convertToSolarData() {
		String csvFilePath = "./SolarInsolationData.csv";
		List<SolarData> result = new ArrayList<SolarData>();
		
		try /*(InputStream inputStream = getClass().getClassLoader().getResourceAsStream(csvFilePath);*/{
			BufferedReader reader = new BufferedReader(new FileReader(csvFilePath));
//			Scanner scanner = new Scanner(new File(csvFilePath));
			
	        String headerLine = reader.readLine();

	        String dataLine;
	        while((dataLine = reader.readLine()) != null) {
	        	String[] values = dataLine.split(";");

		            // Extract the required values
		        int day = Integer.parseInt(values[0]);
		        double incidentRadiation = Double.parseDouble(values[1]);
		        double horizontalRadiation = Double.parseDouble(values[2]);
		        double moduleRadiation = Double.parseDouble(values[3]);
		        LocalDate dataDate = LocalDate.ofYearDay(LocalDate.now().getYear(), day+1);
		       
		            
		        SolarInsolationData solarDayData = new SolarInsolationData(dataDate, horizontalRadiation, incidentRadiation, moduleRadiation);
		        result.add(solarDayData);
	        }
	            
	        if(result.isEmpty()) {
	        	throw new CSVConverterException("Couldn't convert csv file, resulting SolarData is empty!");
	        }
	            
	            // Create and return the SolarInsolationData object
		} catch (Exception e) {
	            e.printStackTrace();
	    }

		return result;
	}

}
