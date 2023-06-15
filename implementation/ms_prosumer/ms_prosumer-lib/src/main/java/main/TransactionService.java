package main;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TransactionService extends Observable {

    private Set<Transaction> transactions = new HashSet<>();

    // Get all transactions
    public Set<Transaction> getAllTransactions() {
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
        List<Transaction> transactionList = this.transactions.stream().collect(Collectors.toList());
        for (int i = 0; i < transactionList.size(); i++) {
            if (transactionList.get(i).getTransactionId() == id) {
                newTransaction.setTransactionId(id);
                this.transactions.remove(transactionList.get(i));
                this.transactions.add(newTransaction);
                notifyObservers();
                return newTransaction;
            }
        }
        this.transactions.add(newTransaction);
        notifyObservers();
        return newTransaction;
    }

    // Delete transaction
    public void deleteTransaction(int id) {
        this.transactions.removeIf(t -> t.getTransactionId() == id);
        notifyObservers();
    }
}
