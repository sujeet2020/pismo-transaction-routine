package com.pismo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "account_id")
    private Account account;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OperationType operationType;

    private double amount;

    private LocalDateTime eventDate;

    public Transaction() {}

    public Transaction(Account account, OperationType operationType, double amount) {
        this.account = account;
        this.operationType = operationType;
        this.amount = amount;
        this.eventDate = LocalDateTime.now();
    }

    public Long getTransactionId() { return transactionId; }
    public Account getAccount() { return account; }
    public OperationType getOperationType() { return operationType; }
    public double getAmount() { return amount; }
    public LocalDateTime getEventDate() { return eventDate; }
}
