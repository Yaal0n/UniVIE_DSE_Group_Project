package main;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class Transaction {
	private int transactionId;
	private Map<String, EOffer> prosumerIds;
	private Instant timestamp;
	private double price;
	private double energy;
	
	
	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", prosumerIds=" + prosumerIds + ", timestamp="
				+ timestamp + ", price=" + price + ", energy=" + energy + "]";
	}
}
