package main;

import java.util.List;

public class Storage extends Prosumer{
	private List<Transaction> transactions;

	public Storage(String prosumerId, float energyAvailable, float initialBalance, List<Producer> producers,
			List<Consumer> consumers, ProsumerNetwork prosumerNetwork) {
		super(prosumerId, energyAvailable, initialBalance, producers, consumers, prosumerNetwork);
	}
	
	public void storeTransaction(Transaction transaction) {
		transactions.add(transaction);
	}
}
