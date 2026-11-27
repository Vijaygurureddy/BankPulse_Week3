
package com.bankpulse.bankpulse;

import com.bankpulse.bankpulse.entity.Account;
import com.bankpulse.bankpulse.entity.Transaction;
import com.bankpulse.bankpulse.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return accountService.createAccount(account);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAccountById(@PathVariable Long id) {
        Account account = accountService.getAccountById(id);

        if (account == null) {
            return ResponseEntity.status(404).body("Account not found");
        }

        return ResponseEntity.ok(account);
    }

    @GetMapping("/{id}/transactions")
    public List<Transaction> getTransactions(@PathVariable Long id) {
        return accountService.getTransactionsByAccountId(id);
    }
 @PostMapping("/{id}/deposit")
public Account deposit(
        @PathVariable Long id,
        @RequestBody AmountRequest request) {
    return accountService.deposit(id, request.getAmount());
}

 @PostMapping("/{id}/withdraw")
public Account withdraw(
        @PathVariable Long id,
        @RequestBody AmountRequest request) {
    return accountService.withdraw(id, request.getAmount());
}
 @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return "Account deleted successfully";
    }

    @PutMapping("/{id}")
    public Account updateAccount(@PathVariable Long id, @RequestParam String name) {
        return accountService.updateAccount(id, name);
    }
}
