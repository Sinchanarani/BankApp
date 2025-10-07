package com.ofss.model;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity
public class Account {
   @Id
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "account_number_seq")
   @SequenceGenerator(name = "account_number_seq", sequenceName = "ACCOUNT_NUMBER_SEQ", allocationSize = 1)
   @Column(name = "ACCOUNT_NUMBER")
   private Long accountNumber;
   @Column(name = "ACCOUNT_CREATION_DATE", nullable = false, updatable = false, insertable = false)
   private LocalDateTime accountCreationDate;
   @Column(name = "ACCOUNT_TYPE")
   private String accountType;
   @Column(precision = 15, scale = 2)  
   private BigDecimal balance;
   @ManyToOne
   @JoinColumn(name = "CUST_ID", referencedColumnName = "CUST_ID", nullable = false)
   private Customer customer;
   @ManyToOne
   @JoinColumn(name = "BANK_ID", referencedColumnName = "BANK_ID", nullable = false)
   private Bank bank;
   public Account() {
   }
   public Account(LocalDateTime accountCreationDate, String accountType, BigDecimal balance, String ifscCode, Customer customer, Bank bank) {
       this.accountCreationDate = accountCreationDate;
       this.accountType = accountType;
       this.balance = balance;
       this.customer = customer;
       this.bank = bank;
   }
   public Long getAccountNumber() {
       return accountNumber;
   }
   public void setAccountNumber(Long accountNumber) {
       this.accountNumber = accountNumber;
   }
   public LocalDateTime getAccountCreationDate() {
       return accountCreationDate;
   }
   public void setAccountCreationDate(LocalDateTime accountCreationDate) {
       this.accountCreationDate = accountCreationDate;
   }
   public String getAccountType() {
       return accountType;
   }
   public void setAccountType(String accountType) {
       this.accountType = accountType;
   }
   public BigDecimal getBalance() {
       return balance;
   }
   public void setBalance(BigDecimal balance) {
       this.balance = balance;
   }
   public Customer getCustomer() {
       return customer;
   }
   public void setCustomer(Customer customer) {
       this.customer = customer;
   }
   public Bank getBank() {
       return bank;
   }
   public void setBank(Bank bank) {
       this.bank = bank;
   }
}