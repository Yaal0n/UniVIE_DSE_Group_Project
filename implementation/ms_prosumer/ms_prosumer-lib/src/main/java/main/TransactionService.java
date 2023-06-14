package main;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService extends Observable {

    private List<Transaction> transactions = new ArrayList<>();

    // Get all transactions
    public List<Transaction> getAllTransactions() {
        return this.transactions;
    }

    // Get transaction by ID
    public Transaction getTransactionById(int id) {
        Optional<Transaction> transaction = this.transactions.stream().filter(t -> t.getTransactionId() == id).findFirst();
        return transaction.orElse(null);
    }

    // Create new transaction
    public Transaction createTransaction(Transaction transaction) {
        this.transactions.add(transaction);
        notifyObservers();
        return transaction;
    }

    // Update transaction
    public Transaction updateTransaction(int id, Transaction newTransaction) {
        for (int i = 0; i < this.transactions.size(); i++) {
            if (this.transactions.get(i).getTransactionId() == id) {
                newTransaction.setTransactionId(id);
                this.transactions.set(i, newTransaction);
                notifyObservers();
                return newTransaction;
            }
        }
        return null;
    }

    // Delete transaction
    public void deleteTransaction(int id) {
        this.transactions.removeIf(t -> t.getTransactionId() == id);
        notifyObservers();
    }
}