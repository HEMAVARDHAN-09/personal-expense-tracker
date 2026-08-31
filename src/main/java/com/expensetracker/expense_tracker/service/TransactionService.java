package com.expensetracker.expense_tracker.service;

import com.expensetracker.expense_tracker.entity.Transaction;
import com.expensetracker.expense_tracker.entity.User;
import com.expensetracker.expense_tracker.repository.TransactionRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    // Add a transaction
    public Transaction addTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    // Get transactions belonging only to the logged-in user
    public List<Transaction> getAllTransactions(User user) {
        return transactionRepository.findByUser(user);
    }

    // Get a transaction only if it belongs to the user
    public Transaction getTransactionById(Long id, User user) {
        return transactionRepository
                .findByIdAndUser(id, user)
                .orElse(null);
    }

    // Delete a transaction only if it belongs to the user
    public boolean deleteTransaction(Long id, User user) {

        Transaction transaction = transactionRepository
                .findByIdAndUser(id, user)
                .orElse(null);

        if (transaction == null) {
            return false;
        }

        transactionRepository.delete(transaction);
        return true;
    }
}