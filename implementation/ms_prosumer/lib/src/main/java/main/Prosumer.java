package main;

import java.util.List;

public class Prosumer {
	private String prosumerId;
	private float energyAvailable;
	private Wallet wallet;
	private List<Producer> producers;
    private List<Consumer> consumers;
	
	public Prosumer(String prosumerId, float energyAvailable, float initialBalance, List<Producer> producers, List<Consumer> consumers) {
		this.prosumerId = prosumerId;
		this.energyAvailable = energyAvailable;
		this.wallet = new Wallet(prosumerId, initialBalance);
		this.producers = producers;
		this.consumers = consumers;
	}
	
	public void produceEnergy() {
		
	}
	
	public void consumeEnergy() {
		
	}
	
	public void balanceEnergy() {
	
	}
	
	public void buyEnergy() {
		
	}
	
	public void sellEnergy() {
		
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("prosumerId=" + prosumerId + ", energyAvailable=" + energyAvailable + ", wallet=" + wallet + "\n");
		for (Producer p : producers) {
			sb.append("      ");
	        sb.append(p.toString()).append("\n");
	    }
		for (Consumer c: consumers) {
			sb.append("      ");
	        sb.append(c.toString()).append("\n");
	    }
	    return sb.toString();
	}
	
	
	
}
