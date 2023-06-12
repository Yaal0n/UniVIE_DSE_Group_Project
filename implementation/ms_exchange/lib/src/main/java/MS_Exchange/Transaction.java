package ms_exchange;

import java.time.Instant;
import java.util.Map;

import main.*;

public class Transaction {
	private int transactionId;
	private Map<String, EOffer> prosumerIds;
	private Instant timestamp;
	private double price;
	private double energy;

	public Transaction() {
		super();
	}

	public Transaction(int transactionId, Map<String, EOffer> prosumerIds, Instant timestamp, double price,
			double energy) {
		super();
		this.transactionId = transactionId;
		this.prosumerIds = prosumerIds;
		this.timestamp = timestamp;
		this.price = price;
		this.energy = energy;
	}

	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", prosumerIds=" + prosumerIds + ", timestamp="
				+ timestamp + ", price=" + price + ", energy=" + energy + "]";
	}

}
