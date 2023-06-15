package exceptions;

public class CSVConverterException extends Exception {
	
	public CSVConverterException(String message) {
		super("CSV Converter error: " + message);
	}

}
