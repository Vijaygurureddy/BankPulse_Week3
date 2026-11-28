package com.bankpulse.bankpulse.service;

import com.bankpulse.bankpulse.entity.Transaction;
import com.bankpulse.bankpulse.repository.TransactionRepository;
import com.bankpulse.bankpulse.entity.Account;
import com.bankpulse.bankpulse.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.bankpulse.bankpulse.exception.AccountNotFoundException;
import com.bankpulse.bankpulse.exception.InsufficientFundsException;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountService(AccountRepository accountRepository,
                         TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Account createAccount(Account account) {

        if (account.getHolderName() == null || account.getHolderName().trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty");
        }

        if (account.getHolderName().trim().length() > 50) {
            throw new IllegalArgumentException("Account holder name cannot exceed 50 characters");
        }

        if (account.getBalance() < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }

        account.setHolderName(account.getHolderName().trim());
        return accountRepository.save(account);
    }

  public Account getAccountById(Long id) {
    return accountRepository.findById(id)
            .orElseThrow(() -> new AccountNotFoundException(
                    "Account with ID " + id + " not found"));
}
public double getBalance(Long id) {
    Account account = getAccountById(id);
    return account.getBalance();
}
    public List<Transaction> getTransactionsByAccountId(Long accountId) {

        Account account = getAccountById(accountId);

        if (account == null) {
            throw new RuntimeException("Account not found");
        }

        return transactionRepository.findByAccountId(accountId);
    }

    @Transactional
    public Account deposit(Long id, double amount) {

        Account account = getAccountById(id);

        if (account == null) {
            throw new RuntimeException("Account not found");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        account.setBalance(account.getBalance() + amount);

        transactionRepository.save(new Transaction("DEPOSIT", amount, account));

        return accountRepository.save(account);
    }

    @Transactional
    public Account withdraw(Long id, double amount) {

        Account account = getAccountById(id);

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

       if (account.getBalance() < amount) {
    throw new InsufficientFundsException("Insufficient balance");
}

        account.setBalance(account.getBalance() - amount);

        transactionRepository.save(new Transaction("WITHDRAW", amount, account));

        return accountRepository.save(account);
    }

    public void deleteAccount(Long id) {

        Account account = getAccountById(id);

        if (account == null) {
            throw new RuntimeException("Account not found");
        }

        accountRepository.delete(account);
    }

    public Account updateAccount(Long id, String newName) {

        Account account = getAccountById(id);

        if (account == null) {
            throw new RuntimeException("Account not found");
        }

        if (newName == null || newName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty");
        }

        if (newName.trim().length() > 50) {
            throw new IllegalArgumentException("Account holder name cannot exceed 50 characters");
        }

        account.setHolderName(newName.trim());
        return accountRepository.save(account);
    }
}