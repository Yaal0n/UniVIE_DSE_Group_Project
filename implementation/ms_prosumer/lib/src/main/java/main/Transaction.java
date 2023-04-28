package main;

import java.util.Date;
import java.util.List;

public class Transaction {
	private int transactionId;
	private float volume;
	private float price;
	private Date timestamp;
	private List<Prosumer> relatedProsumers;
}
