package main;

import java.util.List;

public class Sheduler {
    private List<Consumer> specialConsumers; // consumer1 ECar, consumer6 ECar...
    private boolean consumeWhenPriceLow;
    private float thresholdPrice;

    public Sheduler(List<Consumer> specialConsumers, boolean consumeWhenPriceLow, float thresholdPrice) {
        this.specialConsumers = specialConsumers;
        this.consumeWhenPriceLow = consumeWhenPriceLow;
        this.thresholdPrice = thresholdPrice;
    }

    public void sheduleSpecialConsumers() {
    	for (Consumer consumer : this.specialConsumers) {
    		String prosumerId = consumer.getProsumerId();
    		Prosumer prosumer = EnergyCommunity.findProsumerById(prosumerId);
    		float currentPrice = prosumer.calculatePriceForEnergyUnit();
    		if (consumeWhenPriceLow && currentPrice < this.thresholdPrice) {
                // Buy energy when the price is low
    			consumer.simulateConsumption(); // send to Forecast -> receive -> simulate
            }
    	}
    }

    public static class Builder {
        private List<Consumer> specialConsumers;
        private boolean consumeWhenPriceLow;
        private float thresholdPrice;

        public Builder setSpecialConsumers(List<Consumer> specialConsumers) {
            this.specialConsumers = specialConsumers;
            return this;
        }

        public Builder enableConsumeWhenPriceLow() {
            this.consumeWhenPriceLow = true;
            return this;
        }
        
        public Builder setThresholdPrice(float thresholdPrice) {
            this.thresholdPrice = thresholdPrice;
            return this;
        }
        
        public Sheduler build() {
            return new Sheduler(specialConsumers, consumeWhenPriceLow, thresholdPrice);
        }
    }
}

//List<Consumer> specialConsumers = // Initialize special consumers list
//
//Scheduler scheduler = new Scheduler.Builder()
//        .setSpecialConsumers(specialConsumers)
//        .enableConsumeWhenPriceLow()
//        .build();
//
//scheduler.checkEnergyPrice();
