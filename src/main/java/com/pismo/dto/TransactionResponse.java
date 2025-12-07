package com.pismo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pismo.model.Transaction;

import java.time.LocalDateTime;

public class TransactionResponse {

    @JsonProperty("transaction_id")
    private Long transactionId;

    @JsonProperty("account_id")
    private Long accountId;

    @JsonProperty("operation_type_id")
    private int operationTypeId;

    @JsonProperty("amount")
    private double amount;

    @JsonProperty("event_date")
    private LocalDateTime eventDate;

    public TransactionResponse(Transaction transaction) {
        this.transactionId = transaction.getTransactionId();
        // 🔹 account is now an object, so we go via getAccount()
        this.accountId = transaction.getAccount().getAccountId();
        this.operationTypeId = transaction.getOperationType().getId();
        this.amount = transaction.getAmount();
        this.eventDate = transaction.getEventDate();
    }

    public Long getTransactionId() { return transactionId; }
    public Long getAccountId() { return accountId; }
    public int getOperationTypeId() { return operationTypeId; }
    public double getAmount() { return amount; }
    public LocalDateTime getEventDate() { return eventDate; }
}
