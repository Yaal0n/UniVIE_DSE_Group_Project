package main;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TransactionService extends Observable {
	
	private static final Logger LOG = LoggerFactory.getLogger(ConsumerService.class);

    private Set<Transaction> transactions = new HashSet<>();

    // Get all transactions
    public Set<Transaction> getAllTransactions() {
    	LOG.info("GET: All Transactions were returned");
        return this.transactions;
    }

    // Get transaction by ID
    public Transaction getTransactionById(int id) {
        Optional<Transaction> transaction = this.transactions.stream().filter(t -> t.getTransactionId() == id).findFirst();
        if (!transaction.isPresent()) {
        	LOG.error("GET: No Transaction found with ID {}", id);
            throw new IllegalArgumentException("No Transaction found with ID " + id); 
        }
        LOG.info("GET: Transaction with ID {} was returned", id);
        return transaction.get();
    }

    // Create new transaction
    public Transaction createTransaction(Transaction transaction) {
    	EOffer firstOffer = null;
    	for (Map.Entry<String, EOffer> entry : transaction.getProsumerOffers().entrySet()) {
    		Prosumer prosumer = EnergyCommunity.findProsumerById(entry.getKey());
    		if (prosumer == null) {
            	LOG.error("POST: No Prosumer found with ID {}", entry.getKey());
                throw new IllegalArgumentException("No Prosumer found with ID " + entry.getKey());
            }
    		if (firstOffer == null) {
    			firstOffer = entry.getValue();
    		} else {
    			if (firstOffer == entry.getValue()) {
    				LOG.error("POST: Transaction can not contain two same offer types (Bid, Ask)");
                    throw new IllegalArgumentException("Transaction can not contain two same offer types (Bid, Ask)");
    			}
    		}
    	}
    	try {
    		this.transactions.add(transaction);
    	} catch (Exception e) {
    		LOG.error("POST: Error by Transaction with ID {}", transaction.getTransactionId());
    	}
        notifyObservers();
        LOG.info("POST: Transaction with ID {} was created", transaction.getTransactionId());
        return transaction;
    }

    // Update transaction
    public Transaction updateTransaction(int id, Transaction newTransaction) {
        List<Transaction> transactionList = this.transactions.stream().collect(Collectors.toList());
        for (int i = 0; i < transactionList.size(); i++) {
            if (transactionList.get(i).getTransactionId() == id) {
                newTransaction.setTransactionId(id);
                this.transactions.remove(transactionList.get(i));
                
                EOffer firstOffer = null;
            	for (Map.Entry<String, EOffer> entry : newTransaction.getProsumerOffers().entrySet()) {
            		Prosumer prosumer = EnergyCommunity.findProsumerById(entry.getKey());
            		if (prosumer == null) {
                    	LOG.error("PUT: No Prosumer found with ID {}", entry.getKey());
                        throw new IllegalArgumentException("No Prosumer found with ID " + entry.getKey());
                    }
            		if (firstOffer == null) {
            			firstOffer = entry.getValue();
            		} else {
            			if (firstOffer == entry.getValue()) {
            				LOG.error("PUT: Transaction can not contain two same offer types (Bid, Ask)");
                            throw new IllegalArgumentException("Transaction can not contain two same offer types (Bid, Ask)");
            			}
            		}
            	}
            	try {
            		this.transactions.add(newTransaction);
            	} catch (Exception e) {
            		LOG.error("PUT: Error by Transaction with ID {}", newTransaction.getTransactionId());
            	}
                notifyObservers();
                return newTransaction;
            }
        }
        try {
    		this.transactions.add(newTransaction);
    	} catch (Exception e) {
    		LOG.error("PUT: Error by Transaction with ID {}", newTransaction.getTransactionId());
    	}
        notifyObservers();
        LOG.info("PUT: Transaction with ID {} was updated", newTransaction.getTransactionId());
        return newTransaction;
    }

    // Delete transaction
    public void deleteTransaction(int id) {        
        boolean deleted = this.transactions.removeIf(t -> t.getTransactionId() == id);;
        if (deleted) {
        	LOG.info("DELETE: Transaction with ID {} was deleted", id);
            notifyObservers();
        } else {
        	LOG.error("DELETE: No Transaction found with ID {}", id);
            throw new IllegalArgumentException("No Transaction found with ID: " + id);
        }
    }
}
