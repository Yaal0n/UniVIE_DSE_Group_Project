package ms_exchange;

import java.util.List;

public class CheckIfInstanceHasToTerminate {
	public static boolean checkifSlotsWereEmpty(List<Boolean> wasEmpty) {
		if (wasEmpty.size() == 3)
			return true;
		return false;
	}
}
