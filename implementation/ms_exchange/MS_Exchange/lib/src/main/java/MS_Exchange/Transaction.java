package MS_Exchange;

import java.text.SimpleDateFormat;

public class Transaction {
	SimpleDateFormat timestamp;
	double price;
	double energy;

	public Transaction(SimpleDateFormat timestamp, double price, double energy) {
		super();
		this.timestamp = timestamp;
		this.price = price;
		this.energy = energy;
	}

}
