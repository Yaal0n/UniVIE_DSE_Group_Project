package ms_exchange;

import java.time.Instant;
import java.util.Map;

public class Transaction {
	int transactionId;
	Map<String, EOffer> prosumerIds;
	Instant timestamp;
	double price;
	double energy;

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
