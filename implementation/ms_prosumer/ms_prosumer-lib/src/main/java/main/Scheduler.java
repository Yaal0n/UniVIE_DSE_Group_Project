package main;

import java.util.List;

public class Scheduler {
    private List<Consumer> specialConsumers; // consumer1 ECar, consumer6 ECar...
    private boolean consumeWhenPriceLow;
    private float thresholdPrice;

    public Scheduler(List<Consumer> specialConsumers, boolean consumeWhenPriceLow, float thresholdPrice) {
        this.specialConsumers = specialConsumers;
        this.consumeWhenPriceLow = consumeWhenPriceLow;
        this.thresholdPrice = thresholdPrice;
    }

    public void scheduleSpecialConsumers() {
    	for (Consumer consumer : this.specialConsumers) {
    		String prosumerId = consumer.getProsumerId();
    		Prosumer prosumer = EnergyCommunity.findProsumerById(prosumerId);
    		float currentPrice = prosumer.calculatePriceForEnergyUnit();
    		if (consumeWhenPriceLow && currentPrice < this.thresholdPrice) {
                // Buy energy when the price is low
    			
    			System.out.println("SCHEDULER WAS ENDLY CALLED!!!");
    			System.out.println("");
    			System.out.println("");
    			System.out.println("");
    			System.out.println("");
    			prosumer.sendRequestToForecast(consumer); // send to Forecast -> receive -> simulate
            }
    	}
    }
    
    public List<Consumer> getSpecialConsumers() {
    	return this.specialConsumers;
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
        
        public Scheduler build() {
            return new Scheduler(specialConsumers, consumeWhenPriceLow, thresholdPrice);
        }
    }
}
