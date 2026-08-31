package com.expensetracker.expense_tracker;

import com.expensetracker.expense_tracker.controller.TransactionController;
import com.expensetracker.expense_tracker.entity.Transaction;
import com.expensetracker.expense_tracker.entity.User;
import com.expensetracker.expense_tracker.repository.UserRepository;
import com.expensetracker.expense_tracker.service.TransactionService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExpenseTrackerApplicationTests {

    @Mock
    private TransactionService transactionService;

    @Mock
    private UserRepository userRepository;

    private TransactionController transactionController;

    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        transactionController =
                new TransactionController(
                        transactionService,
                        userRepository
                );

        user = mock(User.class);
    }

    @Test
    void addTransaction_shouldAddTransactionForExistingUser() {

        Transaction transaction = new Transaction(
                500.0,
                "Travel",
                "Train",
                "EXPENSE",
                LocalDate.of(2026, 8, 31)
        );

        when(userRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(user));

        when(transactionService.addTransaction(transaction))
                .thenReturn(transaction);

        ResponseEntity<?> response =
                transactionController.addTransaction(
                        "testuser",
                        transaction
                );

        assertEquals(200, response.getStatusCode().value());
        assertEquals(transaction, response.getBody());

        verify(userRepository).findByUsername("testuser");
        verify(transactionService).addTransaction(transaction);
    }

    @Test
    void addTransaction_shouldReturn401WhenUserDoesNotExist() {

        Transaction transaction = new Transaction();

        when(userRepository.findByUsername("unknown"))
                .thenReturn(Optional.empty());

        ResponseEntity<?> response =
                transactionController.addTransaction(
                        "unknown",
                        transaction
                );

        assertEquals(401, response.getStatusCode().value());
        assertEquals("User not found", response.getBody());

        verify(transactionService, never())
                .addTransaction(any(Transaction.class));
    }

    @Test
    void getAllTransactions_shouldReturnUserTransactions() {

        Transaction transaction1 = new Transaction(
                500.0,
                "Travel",
                "Train",
                "EXPENSE",
                LocalDate.of(2026, 8, 30)
        );

        Transaction transaction2 = new Transaction(
                5000.0,
                "Salary",
                "Monthly Salary",
                "INCOME",
                LocalDate.of(2026, 8, 31)
        );

        when(userRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(user));

        when(transactionService.getAllTransactions(user))
                .thenReturn(List.of(transaction1, transaction2));

        ResponseEntity<?> response =
                transactionController.getAllTransactions("testuser");

        assertEquals(200, response.getStatusCode().value());

        assertEquals(
                List.of(transaction1, transaction2),
                response.getBody()
        );

        verify(transactionService)
                .getAllTransactions(user);
    }

    @Test
    void getTransactionById_shouldReturnTransaction() {

        Transaction transaction = new Transaction(
                100.0,
                "Food",
                "Lunch",
                "EXPENSE",
                LocalDate.of(2026, 8, 31)
        );

        when(userRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(user));

        when(transactionService.getTransactionById(1L, user))
                .thenReturn(transaction);

        ResponseEntity<?> response =
                transactionController.getTransactionById(
                        1L,
                        "testuser"
                );

        assertEquals(200, response.getStatusCode().value());
        assertEquals(transaction, response.getBody());
    }

    @Test
    void getTransactionById_shouldReturn404WhenTransactionDoesNotExist() {

        when(userRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(user));

        when(transactionService.getTransactionById(999L, user))
                .thenReturn(null);

        ResponseEntity<?> response =
                transactionController.getTransactionById(
                        999L,
                        "testuser"
                );

        assertEquals(404, response.getStatusCode().value());
        assertEquals(
                "Transaction not found",
                response.getBody()
        );
    }

    @Test
    void updateTransaction_shouldUpdateExistingTransaction() {

        Transaction existingTransaction = new Transaction(
                500.0,
                "Travel",
                "Train",
                "EXPENSE",
                LocalDate.of(2026, 8, 30)
        );

        Transaction updatedData = new Transaction(
                750.0,
                "Travel",
                "Bus",
                "EXPENSE",
                LocalDate.of(2026, 8, 31)
        );

        when(userRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(user));

        when(transactionService.getTransactionById(1L, user))
                .thenReturn(existingTransaction);

        when(transactionService.addTransaction(existingTransaction))
                .thenReturn(existingTransaction);

        ResponseEntity<?> response =
                transactionController.updateTransaction(
                        1L,
                        "testuser",
                        updatedData
                );

        assertEquals(200, response.getStatusCode().value());

        assertEquals(750.0, existingTransaction.getAmount());
        assertEquals("Travel", existingTransaction.getCategory());
        assertEquals("Bus", existingTransaction.getDescription());
        assertEquals("EXPENSE", existingTransaction.getType());
        assertEquals(
                LocalDate.of(2026, 8, 31),
                existingTransaction.getDate()
        );

        verify(transactionService)
                .addTransaction(existingTransaction);
    }

    @Test
    void updateTransaction_shouldReturn404WhenTransactionDoesNotExist() {

        Transaction updatedData = new Transaction(
                100.0,
                "Food",
                "Lunch",
                "EXPENSE",
                LocalDate.of(2026, 8, 31)
        );

        when(userRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(user));

        when(transactionService.getTransactionById(999L, user))
                .thenReturn(null);

        ResponseEntity<?> response =
                transactionController.updateTransaction(
                        999L,
                        "testuser",
                        updatedData
                );

        assertEquals(404, response.getStatusCode().value());

        verify(transactionService, never())
                .addTransaction(any(Transaction.class));
    }

    @Test
    void deleteTransaction_shouldDeleteExistingTransaction() {

        when(userRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(user));

        when(transactionService.deleteTransaction(1L, user))
                .thenReturn(true);

        ResponseEntity<?> response =
                transactionController.deleteTransaction(
                        1L,
                        "testuser"
                );

        assertEquals(200, response.getStatusCode().value());

        assertEquals(
                "Transaction deleted successfully",
                response.getBody()
        );

        verify(transactionService)
                .deleteTransaction(1L, user);
    }

    @Test
    void deleteTransaction_shouldReturn404WhenTransactionDoesNotExist() {

        when(userRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(user));

        when(transactionService.deleteTransaction(999L, user))
                .thenReturn(false);

        ResponseEntity<?> response =
                transactionController.deleteTransaction(
                        999L,
                        "testuser"
                );

        assertEquals(404, response.getStatusCode().value());

        assertEquals(
                "Transaction not found or does not belong to this user",
                response.getBody()
        );
    }
}