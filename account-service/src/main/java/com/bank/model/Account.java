package com.bank.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "accounts")
public class Account {

    @Id
    private String id;

    private String accountNumber;
    private String holderName;
    private Double balance;
    private Boolean active;

    // 🔥 DEFAULT NO-ARGS CONSTRUCTOR (Required by Spring)
    public Account() {}

    // 🔥 FULL CONSTRUCTOR (Used in Unit Tests)
    public Account(String accountNumber, String holderName, Double balance, Boolean active) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.active = active;
    }

    // --- GETTERS & SETTERS ---

    public String getId() { return id; }

    public void setId(String id) { this.id = id; }

    public String getAccountNumber() { return accountNumber; }

    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getHolderName() { return holderName; }

    public void setHolderName(String holderName) { this.holderName = holderName; }

    public Double getBalance() { return balance; }

    public void setBalance(Double balance) { this.balance = balance; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }
}
