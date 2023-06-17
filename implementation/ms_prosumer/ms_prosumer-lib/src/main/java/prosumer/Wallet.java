package prosumer;

public class Wallet {
	private String prosumerId;
	private float balance;
	
	public Wallet(String prosumerId, float balance) {
		this.prosumerId = prosumerId;
		this.balance = balance;
	}
	
	public void changeBalance(float amount) {
	    this.balance += amount;
	}
	
	public float getBalance() {
		return this.balance;
	}
}
