package com.bankpulse.bankpulse.service;

import com.bankpulse.bankpulse.entity.Account;
import com.bankpulse.bankpulse.entity.Transaction;
import com.bankpulse.bankpulse.repository.AccountRepository;
import com.bankpulse.bankpulse.repository.TransactionRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private AccountService accountService;

    @Test
    void depositShouldIncreaseBalance() {

        // Arrange
        Account account = new Account();
        account.setHolderName("Vijay");
        account.setBalance(1000.0);

        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account));

        when(accountRepository.save(any(Account.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Account result = accountService.deposit(1L, 500.0);

        // Assert
        assertEquals(1500.0, result.getBalance());
        verify(transactionRepository, times(1)).save(any(Transaction.class));
        verify(accountRepository, times(1)).save(account);
    }
        @Test
    void withdrawShouldDecreaseBalance() {

        Account account = new Account();
        account.setHolderName("Vijay");
        account.setBalance(1000.0);

        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account));

        when(accountRepository.save(any(Account.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Account result = accountService.withdraw(1L, 300.0);

        assertEquals(700.0, result.getBalance());

        verify(transactionRepository, times(1))
                .save(any(Transaction.class));
    }


    @Test
    void withdrawShouldThrowInsufficientFunds() {

        Account account = new Account();
        account.setHolderName("Vijay");
        account.setBalance(1000.0);

        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account));

        assertThrows(
                com.bankpulse.bankpulse.exception.InsufficientFundsException.class,
                () -> accountService.withdraw(1L, 1500.0)
        );

        verify(accountRepository, never()).save(any(Account.class));
        verify(transactionRepository, never()).save(any(Transaction.class));
    }


    @Test
    void depositShouldThrowWhenAccountDoesNotExist() {

        when(accountRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                com.bankpulse.bankpulse.exception.AccountNotFoundException.class,
                () -> accountService.deposit(999L, 100.0)
        );

        verify(accountRepository, never()).save(any(Account.class));
        verify(transactionRepository, never()).save(any(Transaction.class));
    }
}