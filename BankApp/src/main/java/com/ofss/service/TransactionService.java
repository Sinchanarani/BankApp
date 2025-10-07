package com.ofss.service;

import com.ofss.model.Account;
import com.ofss.model.AccountRepository;
import com.ofss.model.Transaction;
import com.ofss.model.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // Deposit
    public ResponseEntity<Object> deposit(Long accountNumber, BigDecimal amount) {
        Optional<Account> optionalAccount = accountRepository.findById(accountNumber);
        if (optionalAccount.isEmpty()) {
            return ResponseEntity.status(404).body("Account not found");
        }

        Account account = optionalAccount.get();
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setTransactionType("DEPOSIT");
        transaction.setTransactionDate(LocalDateTime.now());
        transactionRepository.save(transaction);

        return ResponseEntity.ok("Deposit successful. New balance: " + account.getBalance());
    }

    // Withdraw
    public ResponseEntity<Object> withdraw(Long accountNumber, BigDecimal amount) {
        Optional<Account> optionalAccount = accountRepository.findById(accountNumber);
        if (optionalAccount.isEmpty()) {
            return ResponseEntity.status(404).body("Account not found");
        }

        Account account = optionalAccount.get();
        if (account.getBalance().compareTo(amount) < 0) {
            return ResponseEntity.status(400).body("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setTransactionType("WITHDRAW");
        transaction.setTransactionDate(LocalDateTime.now());
        transactionRepository.save(transaction);

        return ResponseEntity.ok("Withdrawal successful. New balance: " + account.getBalance());
    }

    // Transfer
    public ResponseEntity<Object> transfer(Long sourceAccountNumber, Long targetAccountNumber, BigDecimal amount) {
        Optional<Account> sourceOpt = accountRepository.findById(sourceAccountNumber);
        Optional<Account> targetOpt = accountRepository.findById(targetAccountNumber);

        if (sourceOpt.isEmpty() || targetOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Source or target account not found");
        }

        Account source = sourceOpt.get();
        Account target = targetOpt.get();

        if (source.getBalance().compareTo(amount) < 0) {
            return ResponseEntity.status(400).body("Insufficient balance in source account");
        }

        source.setBalance(source.getBalance().subtract(amount));
        target.setBalance(target.getBalance().add(amount));

        accountRepository.save(source);
        accountRepository.save(target);

        Transaction transaction = new Transaction();
        transaction.setAccount(source);
        transaction.setTargetAccount(target);
        transaction.setAmount(amount);
        transaction.setTransactionType("TRANSFER");
        transaction.setTransactionDate(LocalDateTime.now());
        transactionRepository.save(transaction);

        return ResponseEntity.ok("Transfer successful. Source balance: " + source.getBalance() + ", Target balance: " + target.getBalance());
    }
}
