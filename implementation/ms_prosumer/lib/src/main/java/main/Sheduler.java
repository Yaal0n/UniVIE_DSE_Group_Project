package main;

import java.util.List;

public class Sheduler {
    private List<Consumer> specialConsumers;
    private boolean buyWhenPriceLow;
    private boolean sellWhenPriceHigh;

    public Sheduler(List<Consumer> specialConsumers, boolean buyWhenPriceLow, boolean sellWhenPriceHigh) {
        this.specialConsumers = specialConsumers;
        this.buyWhenPriceLow = buyWhenPriceLow;
        this.sellWhenPriceHigh = sellWhenPriceHigh;
    }

    public void checkEnergyPrice() {
        // Logic to check energy prices and determine actions based on configuration
        if (buyWhenPriceLow) {
            // Buy energy when the price is low
            // Perform necessary actions
        }

        if (sellWhenPriceHigh) {
            // Sell energy when the price is high
            // Perform necessary actions
        }
    }

    public void sheduleConsumer() {
        for (Consumer consumer : specialConsumers) {
            // Logic to shedule consumption based on the consumer's prediction type
            // Perform necessary actions
        }
    }

    public static class Builder {
        private List<Consumer> specialConsumers;
        private boolean buyWhenPriceLow;
        private boolean sellWhenPriceHigh;

        public Builder setSpecialConsumers(List<Consumer> specialConsumers) {
            this.specialConsumers = specialConsumers;
            return this;
        }

        public Builder enableBuyWhenPriceLow() {
            this.buyWhenPriceLow = true;
            return this;
        }

        public Builder enableSellWhenPriceHigh() {
            this.sellWhenPriceHigh = true;
            return this;
        }

        public Sheduler build() {
            return new Sheduler(specialConsumers, buyWhenPriceLow, sellWhenPriceHigh);
        }
    }
}

//List<Consumer> specialConsumers = // Initialize special consumers list
//
//Scheduler scheduler = new Scheduler.Builder()
//        .setSpecialConsumers(specialConsumers)
//        .enableBuyWhenPriceLow()
//        .enableSellWhenPriceHigh()
//        .build();
//
//scheduler.checkEnergyPrice();
//scheduler.scheduleConsumer();
