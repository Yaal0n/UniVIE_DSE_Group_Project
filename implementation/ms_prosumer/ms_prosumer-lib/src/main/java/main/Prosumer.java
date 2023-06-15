package main;

import java.util.List;

public class Prosumer implements Observer {
	private ConsumerService consumerService;
	private ProducerService producerService;
	protected String prosumerId;
	protected float energyAvailable;
	private Wallet wallet;
	private List<Producer> producers;
    private List<Consumer> consumers;
    protected ProsumerNetwork prosumerNetwork;
    private static final float ENERGY_PRICE = 0.5f; // Price per unit of energy
	
	public Prosumer(ConsumerService consumerService, ProducerService producerService, String prosumerId, float energyAvailable, float initialBalance, List<Producer> producers, List<Consumer> consumers, ProsumerNetwork prosumerNetwork) {
		this.prosumerId = prosumerId;
		this.energyAvailable = energyAvailable;
		this.wallet = new Wallet(prosumerId, initialBalance);
		this.producers = producers;
		this.consumers = consumers;
		this.prosumerNetwork = prosumerNetwork;
		this.producerService = producerService;
		producerService.addObserver(this);
		this.consumerService = consumerService;
		consumerService.addObserver(this);
	}
	
	public Prosumer(String prosumerId, float energyAvailable, float initialBalance, ProsumerNetwork prosumerNetwork) { // For Storage
		this.prosumerId = prosumerId;
		this.energyAvailable = energyAvailable;
		this.wallet = new Wallet(prosumerId, initialBalance);
		this.prosumerNetwork = prosumerNetwork;
	}
	
	@Override
    public void update() {
        this.producers = producerService.getAllProducersByProsumerId(this.prosumerId);
        this.consumers = consumerService.getAllConsumersByProsumerId(this.prosumerId);
    }
	
	public List<Producer> getProducers() {
		return this.producers;
	}
	
	public List<Consumer> getConsumers() {
		return this.consumers;
	}
	
	public String getId() {
		return this.prosumerId;
	}
	
	public void sendRequestToForecast(Consumer consumer) {
		this.prosumerNetwork.getForecast(consumer.getType(), consumer.getConsumerId()); // consumer here
	}
	
	public void sendRequestToForecast(Producer producer) {
		this.prosumerNetwork.getForecast(producer.getPredictionType(), producer.getProducerId()); // produce here
	}
	
	public void balanceEnergy(float averageEnergy) {
	    if (this.energyAvailable > averageEnergy) {
	        // Prosumer has surplus energy, sell the surplus
	        float surplus = this.energyAvailable - averageEnergy;
	        float price = calculatePriceForEnergyUnit();
	        sellEnergy(surplus, price);
	        //System.out.println("Prosumer " + this.prosumerId + " has send a sell request of " + surplus + " amount of surplus energy for " + price + " euro");
	        // System.out.println("Prosumer " + this.prosumerId + " has sold " + surplus + " amount of surplus energy for " + price + " euro");
	    } else if (this.energyAvailable < averageEnergy) {
	        // Prosumer lacks energy, buy the needed amount
	        float needed = averageEnergy - this.energyAvailable;
	        float price = calculatePriceForEnergyUnit();
	        buyEnergy(needed, price);
	        //System.out.println("Prosumer " + this.prosumerId + " has send a buy request of " + needed + " amount of needed energy for " + price + " euro");
	        // System.out.println("Prosumer " + this.prosumerId + " has bought " + needed + " amount of needed energy for " + price + " euro");
	    }
	    // If energyAvailable == averageEnergy, Prosumer already has balanced energy
	}

	public float calculatePriceForEnergyUnit() {
		System.out.println("AVERAGE: " + EnergyCommunity.calculateAverageEnergy() + " AVAILABLE: " + this.energyAvailable);
		
		float ratio = 1;
		if (this.energyAvailable != 0.0) {
			ratio = EnergyCommunity.calculateAverageEnergy() / this.energyAvailable;
		}
		
		System.out.println("RATIO: " + ratio);

	    // Modify the base energy price based on the ratio
	    float price = ENERGY_PRICE * ratio;
	    
	    System.out.println("PRICE: " + price + " = ENERGY PRICE: " + ENERGY_PRICE + " RATIO: " + ratio);

	    return price;
	}
	
	public void buyEnergy(float volume, float price) {
		System.out.println("OFFER GET from " + this.prosumerId);
	    if (this.wallet.getBalance() >= volume * price) { // Ensure the Prosumer has enough money
	        this.prosumerNetwork.sendOfferToExchange(volume, price * volume, EOffer.Bid);
	    }
	    
	    System.out.println("BUY OFFER WAS SENT from " + this.prosumerId + " Price: " + price * volume + " Volume: " + volume);
	    
	    // After successful transaction:
//        wallet.changeBalance(-volume * price);
//	    energyAvailable += volume;
	}
	
	public void sellEnergy(float volume, float price) {
		System.out.println("OFFER GET from " + this.prosumerId);
	    if (this.energyAvailable >= volume) { // Ensure the Prosumer has enough energy
	        this.prosumerNetwork.sendOfferToExchange(volume, price * volume, EOffer.Ask);
	    }
	    
	    System.out.println("SELL OFFER WAS SENT from " + this.prosumerId);
	    
	    // After successful transaction:
//	    wallet.changeBalance(volume * price);
//        energyAvailable -= volume;
	}
	
	public float getEnergyAvailable() {
		return this.energyAvailable;
	}
	
	public void setEnergyAvailable(float energy) {
		this.energyAvailable += energy;
	}
	
	public void changeBalance(float volume) {
		this.wallet.changeBalance(volume * ENERGY_PRICE);
		this.energyAvailable += volume;
	}
}
