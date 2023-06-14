package main;

import java.util.List;
import java.util.Set;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;

public class StorageManager implements Observer {
    private List<Storage> storages;
    private static Set<Transaction> transactions;
    private float capacity;
    private long inactivityPeriod;
    private TransactionService transactionService;

    public StorageManager(TransactionService transactionService, float capacity, long inactivityPeriod) {
        this.capacity = capacity;
        this.inactivityPeriod = inactivityPeriod;
        this.transactionService = transactionService;
        transactionService.addObserver(this);
        storages = new ArrayList<>();
        transactions = new HashSet<>();
    }

    public void createNewStorage(String storageId, float energyAvailable, float initialBalance, ProsumerNetwork prosumerNetwork) {
        // Use your actual Storage constructor here
        Storage storage = new Storage(storageId, energyAvailable, initialBalance, prosumerNetwork);
        storages.add(storage);
    }

    public Storage getAvailableStorage() {
        for (Storage storage : storages) {
            if (storage.getEnergyAvailable() < capacity && storage.isActive()) {
                return storage;
            }
        }
        // If no available storage is found, create a new one and return it
        
        //createNewStorage(storages.size() + 1 + "", 0f, 1000f); // Add new ProsumerNetwork with next available port and "localhost"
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
    
    public static void storeTransaction(Transaction transaction) {
		transactions.add(transaction);
	}

    // TO TEST
	@Override
	public String toString() {
		return "StorageManager [storages=" + storages + "]";
	}
	
	@Override
    public void update() {
        transactions.addAll(transactionService.getAllTransactions());
    }

    
    
}
