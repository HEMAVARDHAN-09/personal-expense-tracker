package com.expensetracker.expense_tracker.controller;

import com.expensetracker.expense_tracker.entity.Transaction;
import com.expensetracker.expense_tracker.entity.User;
import com.expensetracker.expense_tracker.repository.UserRepository;
import com.expensetracker.expense_tracker.service.TransactionService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    private final TransactionService transactionService;
    private final UserRepository userRepository;

    public TransactionController(
            TransactionService transactionService,
            UserRepository userRepository) {

        this.transactionService = transactionService;
        this.userRepository = userRepository;
    }

    // ================================
    // ADD TRANSACTION
    // ================================
    @PostMapping
    public ResponseEntity<?> addTransaction(
            @RequestParam String username,
            @RequestBody Transaction transaction) {

        User user = userRepository
                .findByUsername(username)
                .orElse(null);

        if (user == null) {
            return ResponseEntity
                    .status(401)
                    .body("User not found");
        }

        transaction.setUser(user);

        return ResponseEntity.ok(
                transactionService.addTransaction(transaction)
        );
    }

    // ================================
    // GET ALL TRANSACTIONS
    // ================================
    @GetMapping
    public ResponseEntity<?> getAllTransactions(
            @RequestParam String username) {

        User user = userRepository
                .findByUsername(username)
                .orElse(null);

        if (user == null) {
            return ResponseEntity
                    .status(401)
                    .body("User not found");
        }

        List<Transaction> transactions =
                transactionService.getAllTransactions(user);

        return ResponseEntity.ok(transactions);
    }

    // ================================
    // GET TRANSACTION BY ID
    // ================================
    @GetMapping("/{id}")
    public ResponseEntity<?> getTransactionById(
            @PathVariable Long id,
            @RequestParam String username) {

        User user = userRepository
                .findByUsername(username)
                .orElse(null);

        if (user == null) {
            return ResponseEntity
                    .status(401)
                    .body("User not found");
        }

        Transaction transaction =
                transactionService.getTransactionById(id, user);

        if (transaction == null) {
            return ResponseEntity
                    .status(404)
                    .body("Transaction not found");
        }

        return ResponseEntity.ok(transaction);
    }

    // ================================
    // UPDATE TRANSACTION
    // ================================
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTransaction(
            @PathVariable Long id,
            @RequestParam String username,
            @RequestBody Transaction transaction) {

        User user = userRepository
                .findByUsername(username)
                .orElse(null);

        if (user == null) {
            return ResponseEntity
                    .status(401)
                    .body("User not found");
        }

        Transaction existingTransaction =
                transactionService.getTransactionById(id, user);

        if (existingTransaction == null) {
            return ResponseEntity
                    .status(404)
                    .body("Transaction not found or does not belong to this user");
        }

        existingTransaction.setAmount(transaction.getAmount());
        existingTransaction.setCategory(transaction.getCategory());
        existingTransaction.setDescription(transaction.getDescription());
        existingTransaction.setType(transaction.getType());
        existingTransaction.setDate(transaction.getDate());

        Transaction updatedTransaction =
                transactionService.addTransaction(existingTransaction);

        return ResponseEntity.ok(updatedTransaction);
    }

    // ================================
    // DELETE TRANSACTION
    // ================================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTransaction(
            @PathVariable Long id,
            @RequestParam String username) {

        User user = userRepository
                .findByUsername(username)
                .orElse(null);

        if (user == null) {
            return ResponseEntity
                    .status(401)
                    .body("User not found");
        }

        boolean deleted =
                transactionService.deleteTransaction(id, user);

        if (!deleted) {
            return ResponseEntity
                    .status(404)
                    .body("Transaction not found or does not belong to this user");
        }

        return ResponseEntity.ok(
                "Transaction deleted successfully"
        );
    }
}