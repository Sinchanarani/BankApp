package com.ofss.controller;

import com.ofss.model.Account;
import com.ofss.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    // 1. List all accounts
    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    // 2. Get account by account number
    @GetMapping("/{accountNumber}")
    public ResponseEntity<Account> getAccountById(@PathVariable Long accountNumber) {
        Account account = accountService.getAccountById(accountNumber);
        return ResponseEntity.ok(account);
    }

    // 3. Add a new account
    @PostMapping
    public ResponseEntity<String> addAccount(@RequestBody Account account) {
        Account savedAccount = accountService.addAccount(account);
        return ResponseEntity.ok("Account created with account number: " + savedAccount.getAccountNumber());
    }

    // 4. Update account partially (PATCH)
    @PatchMapping("/{accountNumber}")
    public ResponseEntity<Object> updateAccountPartial(@PathVariable Long accountNumber, @RequestBody Account account) {
        return accountService.updateAccountPartial(accountNumber, account);
    }

    // 5. Update account fully (POST to existing account)
    @PostMapping("/{accountNumber}")
    public ResponseEntity<Object> updateAccountFull(@PathVariable Long accountNumber, @RequestBody Account account) {
        return accountService.updateAccountFull(accountNumber, account);
    }
}
