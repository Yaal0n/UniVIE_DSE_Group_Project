package main;

import java.util.List;

public class Storage extends Prosumer{
	private List<Transaction> transactions;

	public Storage(String prosumerId, float energyAvailable, float initialBalance, List<Producer> producers,
			List<Consumer> consumers) {
		super(prosumerId, energyAvailable, initialBalance, producers, consumers);
	}
	
	public void storeTransaction(Transaction transaction) {
		transactions.add(transaction);
	}
}
