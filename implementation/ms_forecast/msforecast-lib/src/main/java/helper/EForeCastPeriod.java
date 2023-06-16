package helper;

import java.util.Random;

public enum EForeCastPeriod {
	DAY (1),
	WEEK (7),
	MONTH (30),
	YEAR (365);
	private Random random = new Random();
	private final int amountDays;
	
	EForeCastPeriod(int days) {
		amountDays = days;
	}

	public EForeCastPeriod getRandomPeriod() {
		int randomPeriod = random.nextInt(EForeCastPeriod.values().length);
		return EForeCastPeriod.values()[randomPeriod];
	}

	public int getAmountDays() {
		return amountDays;
	}
}
