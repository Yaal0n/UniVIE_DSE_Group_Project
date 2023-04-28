package main;

public class Wallet {
	private String prosumerId;
	private float balance;
	
	public Wallet(String prosumerId, float balance) {
		this.prosumerId = prosumerId;
		this.balance = balance;
	}
	
	public void changeBalance() {
		
	}

	@Override
	public String toString() {
		return balance + "";
	}
	
	
}
