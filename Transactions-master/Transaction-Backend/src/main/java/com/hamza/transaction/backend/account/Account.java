package com.hamza.transaction.backend.account;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import jakarta.persistence.*;

@Entity
@Table
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    @JacksonXmlProperty(localName = "accountNumber")
    private String accountNumber;

    @JacksonXmlProperty(localName = "amount")
    private double amount;

    @JacksonXmlProperty(localName = "currency")
    @Enumerated(EnumType.STRING)
    private Currency currency;

    @JacksonXmlProperty(localName = "transactionDate")
    private String transactionDate;


    public Account() {

    }

    public Account(String accountNumber, double amount, Currency currency, String transactionDate) {
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.currency = currency;
        this.transactionDate = transactionDate;
    }

    public Long getId() { return id; }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", accountNumber='" + accountNumber + '\'' +
                ", amount=" + amount +
                ", currency=" + currency +
                ", transactionDate='" + transactionDate + '\'' +
                '}';
    }
}
