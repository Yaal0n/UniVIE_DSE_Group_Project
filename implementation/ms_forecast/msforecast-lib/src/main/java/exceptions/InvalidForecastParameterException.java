package exceptions;

public class InvalidForecastParameterException extends Exception{

	public InvalidForecastParameterException(String message) {
		super("Invalid forecast parameter: " + message);
	}

}
