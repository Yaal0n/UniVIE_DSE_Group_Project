package transaction;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import consumer.ConsumerService;
import energyCommunity.EnergyCommunity;
import messageData.EOffer;
import messageData.Transaction;
import observer.Observable;
import prosumer.Prosumer;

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
    
    public Set<Transaction> getTransactions() { // For inner methods to not show log
        return this.transactions;
    }

    // Get all transactions
	public Set<Transaction> getAllTransactions() {
    	LOG.info("GET: All Transactions were returned");
        return this.transactions;
    }

    // Get transaction by ID
    public Transaction getTransactionById(long id) {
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
    	Optional<Transaction> transactionCheck = this.transactions.stream().filter(t -> t.getTransactionId() == transaction.getTransactionId()).findFirst();
        if (transactionCheck.isPresent()) {
        	LOG.error("POST: Transaction with ID {} already exists", transaction.getTransactionId());
            throw new IllegalArgumentException("Transaction with ID " + transaction.getTransactionId() + " already exist"); 
        } else {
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
        }
        return transaction;
    }

    // Update transaction
    public Transaction updateTransaction(long id, Transaction newTransaction) {
    	Optional<Transaction> transaction = this.transactions.stream().filter(t -> t.getTransactionId() == id).findFirst();
        if (!transaction.isPresent()) {
        	LOG.error("PUT: No Transaction found with ID {}", id);
            throw new IllegalArgumentException("No Transaction found with ID " + id); 
        } else {
            newTransaction.setTransactionId(id);
            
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
        		this.transactions.remove(transaction.get());
        		this.transactions.add(newTransaction);
        		notifyObservers();
        	} catch (Exception e) {
        		LOG.error("PUT: Error by Transaction with ID {}", newTransaction.getTransactionId());
        	}
        }
        LOG.info("PUT: Transaction with ID {} was updated", newTransaction.getTransactionId());
        return newTransaction;
    }

    // Delete transaction
    public void deleteTransaction(long id) {        
        boolean deleted = this.transactions.removeIf(t -> t.getTransactionId() == id);;
        if (deleted) {
        	LOG.info("DELETE: Transaction with ID {} was deleted", id);
            notifyObservers();
        } else {
        	LOG.error("DELETE: No Transaction found with ID {}", id);
            throw new IllegalArgumentException("No Transaction found with ID " + id);
        }
    }
}
