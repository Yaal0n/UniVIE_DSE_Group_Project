package storage;

import java.util.List;
import java.util.Set;

import messageData.Transaction;
import observer.Observer;
import prosumer.ProsumerNetwork;
import transaction.TransactionService;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;

public class StorageManager implements Observer {
    private List<Storage> storages;
    private Set<Transaction> transactions;
    private float capacity;
    private long inactivityPeriod;
    private TransactionService transactionService;
    private String ipAddress;
    private int nextFreePortForSend;
    private int nextFreePortForReceive;

    public StorageManager(TransactionService transactionService, float capacity, long inactivityPeriod) {
    	this.transactionService = transactionService;
    	transactionService.addObserver(this);
    	
        this.capacity = capacity;
        this.inactivityPeriod = inactivityPeriod;
        
        storages = new ArrayList<>();
        this.transactions = new HashSet<>();
    }
    
    public void setSettingsForNetwork(String ipAddress, int nextFreePortForSend, int nextFreePortForReceive) {
    	this.ipAddress = ipAddress;
        this.nextFreePortForSend = nextFreePortForSend;
        this.nextFreePortForReceive = nextFreePortForReceive;
    }

    public Storage createNewStorage(String storageId, float energyAvailable, float initialBalance, ProsumerNetwork prosumerNetwork) {
        Storage storage = new Storage(storageId, energyAvailable, initialBalance, prosumerNetwork);
        storages.add(storage);
        return storage;
    }

    public Storage getAvailableStorage() {
        for (Storage storage : storages) {
            if (storage.getEnergyAvailable() < capacity * 0.9 && storage.isActive()) {
                return storage;
            }
        }
        
        // If no available storage is found, create a new one and return it
        createNewStorage(storages.size() + 1 + "", 0f, 1000f, new ProsumerNetwork(this.ipAddress, this.nextFreePortForSend, this.nextFreePortForReceive));
        this.nextFreePortForSend++;
        this.nextFreePortForReceive++;
        return storages.get(storages.size() - 1);
    }

    public void checkAndDeactivateStorages() {
        Instant now = Instant.now();
        for (Storage storage : storages) {
            if (Duration.between(storage.getLastActiveTime(), now).toMillis() > inactivityPeriod) {
                storage.setActive(false);
            }
        }
    }
    
    public void storeTransaction(Transaction transaction) {
		this.transactions.add(transaction);
		this.transactionService.createTransaction(transaction);
	}

    // TO TEST
	@Override
	public String toString() {
		return "StorageManager [storages=" + storages + "]";
	}
	
	@Override
    public void update() {
        this.transactions.clear();
        this.transactions.addAll(transactionService.getTransactions());
    }

    public Set<Transaction> getTransactions() {
    	return this.transactions;
    }
    
}
