package MS_Exchange;

import java.util.Date;
import java.util.List;

public class Transaction {
	int transactionId;
	List<String> prosumerIds;
	Date timestamp;
	double price;
	double energy;

	public Transaction() {
		super();
	}

	public Transaction(int transactionId, List<String> prosumerIds, Date timestamp, double price, double energy) {
		super();
		this.transactionId = transactionId;
		this.prosumerIds = prosumerIds;
		this.timestamp = timestamp;
		this.price = price;
		this.energy = energy;
	}

}
