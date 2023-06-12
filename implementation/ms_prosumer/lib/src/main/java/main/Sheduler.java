package main;

import java.util.List;

public class Sheduler {
    private List<Consumer> specialConsumers;
    private boolean consumeWhenPriceLow;
    private float thresholdPrice;

    public Sheduler(List<Consumer> specialConsumers, boolean consumeWhenPriceLow, float thresholdPrice) {
        this.specialConsumers = specialConsumers;
        this.consumeWhenPriceLow = consumeWhenPriceLow;
        this.thresholdPrice = thresholdPrice;
    }

    public void checkEnergyPrice() {
        float currentPrice = Prosumer.getEnergyPrice(); // get current energy price
        		
        if (consumeWhenPriceLow && currentPrice < thresholdPrice) {
            // Buy energy when the price is low
            sheduleSpecialConsumers();
        }
    }

    private void sheduleSpecialConsumers() {
        for (Consumer consumer : specialConsumers) {
            consumer.simulateConsumption();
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
