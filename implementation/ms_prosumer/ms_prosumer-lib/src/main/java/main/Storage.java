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
    private static final float SELLING_PRICE_FACTOR = 0.8f; // 20% less than base price
    private static final float BUYING_PRICE_FACTOR = 1.2f; // 20% more than base price
	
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
		float energyDifference = getEnergyAvailable() - averageEnergy;
		System.out.println("Storage " + this.prosumerId + ". ener differ = " + energyDifference);
		
		if (energyDifference > 0) {
	        // The storage will sell energy for a low price
	        float sellingPrice = determineSellingPrice();
	        
	        // Sell only the excess energy
	        sellEnergy(energyDifference, sellingPrice);
	        
	    } else if (energyDifference < 0) {
	        // The storage will buy energy for a high price
	        float buyingPrice = determineBuyingPrice();
	        
	        System.out.println("Buying Price For Storage: " + buyingPrice);
	        
	        // Buy only the deficient energy
	        buyEnergy(-energyDifference, buyingPrice);
	    }
	}
	
	private float determineSellingPrice() {
        // Determine selling price as a fraction of the base energy price
        return super.calculatePriceForEnergyUnit() * SELLING_PRICE_FACTOR;
    }

    private float determineBuyingPrice() {
    	
    	System.out.println("SUPER PRICE PER UNIT: " + super.calculatePriceForEnergyUnit() + " FACTOR: " + BUYING_PRICE_FACTOR);
        // Determine buying price as a fraction of the base energy price
        return super.calculatePriceForEnergyUnit() * BUYING_PRICE_FACTOR;
    }
	
	@Override
    public void buyEnergy(float volume, float price) { // REFACTOR
		System.out.println("STORAGE " + this.prosumerId + " TRIES TO BUY " + volume + " ENERGY FOR " + price);
        if (this.getEnergyAvailable() + volume <= this.capacity) {
        	System.out.println("STORAGE " + this.prosumerId + " HAS BOUGHT");
            super.buyEnergy(volume, price);
            this.lastActiveTime = Instant.now();
        }
    }
	
	@Override
    public void sellEnergy(float volume, float price) { // REFACTOR
		System.out.println("STORAGE " + this.prosumerId + " TRIES TO SELL");
        if (this.getEnergyAvailable() - volume >= 0) {
            super.sellEnergy(volume, price);
            System.out.println("STORAGE " + this.prosumerId + " HAS SOLD");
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
