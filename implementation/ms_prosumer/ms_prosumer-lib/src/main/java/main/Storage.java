package main;

import java.time.Instant;
import java.util.Map;
import java.util.HashMap;

public class Storage extends Prosumer {
	private float capacity;
    private Instant lastActiveTime;
    private boolean isActive;
    private static final float DEFAULT_CAPACITY = 1000.0f; // Default capacity of 1000 kWh
    private static final long DEFAULT_INACTIVITY_PERIOD = 3600000L; // Default inactivity period of 1 hour

	
	// REST TEST (ProducerService)
	public Storage(String prosumerId, float energyAvailable, float initialBalance, ProsumerNetwork prosumerNetwork, float capacity) {
	        super(prosumerId, energyAvailable, initialBalance, prosumerNetwork);
	        this.capacity = capacity > 0 ? capacity : DEFAULT_CAPACITY;
	        this.lastActiveTime = Instant.now();
	        this.isActive = true;
	}
	
	public Storage(String prosumerId, float energyAvailable, float initialBalance, ProsumerNetwork prosumerNetwork) {
        this(prosumerId, energyAvailable, initialBalance, prosumerNetwork, DEFAULT_CAPACITY);
    }
	
	public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
	
	public boolean isActive() {
        return isActive;
    }
	
	@Override
	public void balanceEnergy(float averageEnergy) {
		//
	}
	
	@Override
    public void buyEnergy(float volume, float price) { // REFACTOR
        if (this.getEnergyAvailable() + volume <= this.capacity) {
            super.buyEnergy(volume, price);
            Map<String, EOffer> offers = new HashMap<>();
            offers.put(this.getId(), EOffer.Bid);
            // transactions.add(new Transaction(transactions.size() + 1, offers, Instant.now(), price, volume)); // transactions.size() + 1 -> TransactionId
            this.prosumerNetwork.sendOfferToExchange(volume, price, EOffer.Bid);
            this.lastActiveTime = Instant.now();
        }
    }
	
	@Override
    public void sellEnergy(float volume, float price) { // REFACTOR
        if (this.getEnergyAvailable() - volume >= 0) {
            super.sellEnergy(volume, price);
            Map<String, EOffer> offers = new HashMap<>();
            offers.put(this.getId(), EOffer.Ask);
            // transactions.add(new Transaction(transactions.size() + 1, offers, Instant.now(), price, volume));
            this.lastActiveTime = Instant.now();
        }
    }

	public Instant getLastActiveTime() {
		return this.lastActiveTime;
	}
	
	
	// TO TEST
	@Override
	public String toString() {
	    return "Storage{" +
	            "prosumerId=" + getId() +
	            ", energyAvailable=" + getEnergyAvailable() +
	            ", capacity=" + capacity +
	            ", lastActiveTime=" + lastActiveTime +
	            ", isActive=" + isActive +
	            '}';
	}

	
}
