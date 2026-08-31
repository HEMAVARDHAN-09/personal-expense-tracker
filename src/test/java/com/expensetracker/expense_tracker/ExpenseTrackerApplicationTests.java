package com.expensetracker.expense_tracker;

import com.expensetracker.expense_tracker.entity.Transaction;
import com.expensetracker.expense_tracker.entity.User;
import com.expensetracker.expense_tracker.repository.TransactionRepository;
import com.expensetracker.expense_tracker.service.TransactionService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExpenseTrackerApplicationTests {

    @Mock
    private TransactionRepository transactionRepository;

    private TransactionService transactionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        transactionService = new TransactionService(transactionRepository);
    }

    @Test
    void addTransaction_shouldSaveTransaction() {
        Transaction transaction = mock(Transaction.class);

        when(transactionRepository.save(transaction)).thenReturn(transaction);

        Transaction result = transactionService.addTransaction(transaction);

        assertNotNull(result);
        assertEquals(transaction, result);

        verify(transactionRepository, times(1)).save(transaction);
    }

    @Test
    void getAllTransactions_shouldReturnUserTransactions() {
        User user = mock(User.class);
        Transaction transaction1 = mock(Transaction.class);
        Transaction transaction2 = mock(Transaction.class);

        List<Transaction> transactions = List.of(transaction1, transaction2);

        when(transactionRepository.findByUser(user)).thenReturn(transactions);

        List<Transaction> result = transactionService.getAllTransactions(user);

        assertEquals(2, result.size());
        assertEquals(transactions, result);

        verify(transactionRepository, times(1)).findByUser(user);
    }

    @Test
    void getTransactionById_shouldReturnTransactionWhenUserOwnsIt() {
        User user = mock(User.class);
        Transaction transaction = mock(Transaction.class);

        when(transactionRepository.findByIdAndUser(1L, user))
                .thenReturn(Optional.of(transaction));

        Transaction result = transactionService.getTransactionById(1L, user);

        assertNotNull(result);
        assertEquals(transaction, result);

        verify(transactionRepository, times(1))
                .findByIdAndUser(1L, user);
    }

    @Test
    void getTransactionById_shouldReturnNullWhenTransactionDoesNotExist() {
        User user = mock(User.class);

        when(transactionRepository.findByIdAndUser(999L, user))
                .thenReturn(Optional.empty());

        Transaction result = transactionService.getTransactionById(999L, user);

        assertNull(result);

        verify(transactionRepository, times(1))
                .findByIdAndUser(999L, user);
    }

    @Test
    void deleteTransaction_shouldDeleteWhenTransactionExists() {
        User user = mock(User.class);
        Transaction transaction = mock(Transaction.class);

        when(transactionRepository.findByIdAndUser(1L, user))
                .thenReturn(Optional.of(transaction));

        boolean result = transactionService.deleteTransaction(1L, user);

        assertTrue(result);

        verify(transactionRepository, times(1)).delete(transaction);
    }

    @Test
    void deleteTransaction_shouldReturnFalseWhenTransactionDoesNotExist() {
        User user = mock(User.class);

        when(transactionRepository.findByIdAndUser(999L, user))
                .thenReturn(Optional.empty());

        boolean result = transactionService.deleteTransaction(999L, user);

        assertFalse(result);

        verify(transactionRepository, never()).delete(any(Transaction.class));
    }
}