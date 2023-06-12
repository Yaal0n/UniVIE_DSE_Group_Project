package ms_exchange;

public class CheckIfInstanceHasToTerminate {

	static int emptyCounter = 0;

	public CheckIfInstanceHasToTerminate() {
		super();
	}

	public static boolean checkifSlotsWereEmpty() {
		if (emptyCounter >= 3)
			return true;
		return false;
	}

	public static int getEmptyCounter() {
		return emptyCounter;
	}

	public static void setEmptyCounter() {
		++emptyCounter;
		System.out.println("emptyCounter: " + emptyCounter);
	}
}
