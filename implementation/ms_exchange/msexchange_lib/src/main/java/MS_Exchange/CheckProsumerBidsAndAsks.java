package ms_exchange;

public class CheckProsumerBidsAndAsks {

	public static int asks;
	public static int bids;

	public static int getAsks() {
		return asks;
	}

	public static void setAsks() {
		++asks;
		System.out.println("Asks: " + asks);
	}

	public static int getBids() {
		return bids;
	}

	public static void setBids() {
		++bids;
		System.out.println("Bids: " + bids);
	}

	public static void clearBidsAndAsks() {
		asks = 0;
		bids = 0;
	}

}
