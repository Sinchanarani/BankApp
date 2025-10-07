package com.ofss.service;

import com.ofss.model.Account;
import com.ofss.model.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    // 1. Get all accounts
    public List<Account> getAllAccounts() {
        List<Account> accounts = new ArrayList<>();
        accountRepository.findAll().forEach(accounts::add);
        return accounts;
    }

    // 2. Get account by ID
    public Account getAccountById(Long accountNumber) {
        return accountRepository.findById(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account with ID " + accountNumber + " not found"));
    }

    // 3. Add a new account
    public Account addAccount(Account account) {
        return accountRepository.save(account);
    }

    // 4. Partial update (PATCH)
    public ResponseEntity<Object> updateAccountPartial(Long accountNumber, Account updatedAccount) {
        Optional<Account> optionalAccount = accountRepository.findById(accountNumber);
        if (optionalAccount.isPresent()) {
            Account existingAccount = optionalAccount.get();
            if (updatedAccount.getAccountType() != null) {
                existingAccount.setAccountType(updatedAccount.getAccountType());
            }
            if (updatedAccount.getBalance() != null && updatedAccount.getBalance().compareTo(BigDecimal.ZERO) != 0) {
                existingAccount.setBalance(updatedAccount.getBalance());
            }
            accountRepository.save(existingAccount);
            return ResponseEntity.ok(existingAccount);
        } else {
            return ResponseEntity.status(404).body("Account with ID " + accountNumber + " not found");
        }
    }

    // 5. Full update (POST to existing account)
    public ResponseEntity<Object> updateAccountFull(Long accountNumber, Account updatedAccount) {
        Optional<Account> optionalAccount = accountRepository.findById(accountNumber);
        if (optionalAccount.isPresent()) {
            Account existingAccount = optionalAccount.get();
            existingAccount.setAccountType(updatedAccount.getAccountType());
            existingAccount.setBalance(updatedAccount.getBalance());
            accountRepository.save(existingAccount);
            return ResponseEntity.ok(existingAccount);
        } else {
            return ResponseEntity.status(404).body("Account with ID " + accountNumber + " not found");
        }
    }
}
