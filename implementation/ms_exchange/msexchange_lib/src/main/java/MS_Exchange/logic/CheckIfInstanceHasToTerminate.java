package ms_exchange.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CheckIfInstanceHasToTerminate {

	private static int emptyCounter = 0;

	private static Logger logger = LoggerFactory.getLogger(CheckIfInstanceHasToTerminate.class);

	public CheckIfInstanceHasToTerminate() {
		super();
	}

	public static boolean checkifSlotsWereEmpty() {
		if (emptyCounter == 3) {
			emptyCounter = 0;
			return true;
		}
		return false;
	}

	public static int getEmptyCounter() {
		return emptyCounter;
	}

	public static void setEmptyCounter() {
		++emptyCounter;
		logger.debug("EmptyCounter: " + emptyCounter);
	}
}
