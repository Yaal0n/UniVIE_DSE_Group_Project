package prosumer;

import java.util.List;

import consumer.Consumer;
import consumer.ConsumerService;
import energyCommunity.EnergyCommunity;
import messageData.EOffer;
import observer.Observer;
import producer.Producer;
import producer.ProducerService;

public class Prosumer implements Observer {
	private ConsumerService consumerService;
	private ProducerService producerService;
	protected String prosumerId;
	protected float energyAvailable;
	private Wallet wallet;
	private List<Producer> producers;
    private List<Consumer> consumers;
    protected ProsumerNetwork prosumerNetwork;
    public static final float ENERGY_PRICE = 0.5f; // Price per unit of energy
	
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
		this.prosumerNetwork.getForecast(consumer.getType(), consumer.getConsumerId()); // consume here
	}
	
	public void sendRequestToForecast(Producer producer) {
		this.prosumerNetwork.getForecast(producer.getPredictionType(), producer.getProducerId()); // produce here
	}
	
	public void balanceEnergy(float averageEnergy) {
	    if (getEnergyAvailable() > averageEnergy) {
	        // Prosumer has surplus energy, sell the surplus
	        float surplus = this.energyAvailable - averageEnergy;
	        float price = calculatePriceForEnergyUnit();
	        sellEnergy(surplus, price);
	    } else if (getEnergyAvailable() < averageEnergy) {
	        // Prosumer lacks energy, buy the needed amount
	        float needed = averageEnergy - this.energyAvailable;
	        float price = calculatePriceForEnergyUnit();
	        buyEnergy(needed, price);
	    }
	    // If energyAvailable == averageEnergy, Prosumer already has balanced energy
	}

	public float calculatePriceForEnergyUnit() {		
		float ratio = 1.0f;
		if (this.energyAvailable != 0.0 && EnergyCommunity.calculateAverageEnergy() > 0 && this.energyAvailable > 0) {
			ratio = EnergyCommunity.calculateAverageEnergy() / this.energyAvailable;
		}
		
	    // Base energy price based on the ratio
	    float price = ENERGY_PRICE * ratio;
	    return price;
	}
	
	public void buyEnergy(float volume, float price) {
	    if (this.wallet.getBalance() >= volume * price) { // Ensure the Prosumer has enough money
	        this.prosumerNetwork.sendOfferToExchange(volume, price * volume, EOffer.Bid);
	    }
	}
	
	public void sellEnergy(float volume, float price) {
	    if (this.energyAvailable >= volume && this.wallet.getBalance() >= volume * price) { // Ensure the Prosumer has enough energy
	        this.prosumerNetwork.sendOfferToExchange(volume, price * volume, EOffer.Ask);
	    }
	}
	
	public float getEnergyAvailable() {
		return this.energyAvailable;
	}
	
	public void setEnergyAvailable(float energy) {
		this.energyAvailable += energy;
	}
	
	public void changeBalance(float price) {
		this.wallet.changeBalance(price);
	}
	
	public float getBalance() {
		return this.wallet.getBalance();
	}
}
