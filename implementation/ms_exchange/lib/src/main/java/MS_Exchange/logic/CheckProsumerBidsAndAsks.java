package ms_exchange.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CheckProsumerBidsAndAsks {

	private static int asks = 0;
	private static int bids = 0;

	private static Logger logger = LoggerFactory.getLogger(CheckProsumerBidsAndAsks.class);

	public static int getAsks() {
		return asks;
	}

	public static void setAsks() {
		++asks;
		logger.debug("Asks in CheckProsumerBidsAndAsks: " + asks);
	}

	public static int getBids() {
		return bids;
	}

	public static void setBids() {
		++bids;
		logger.debug("Bids in CheckProsumerBidsAndAsks: " + bids);
	}

	public static void clearBidsAndAsks() {
		asks = 0;
		bids = 0;
	}

}
