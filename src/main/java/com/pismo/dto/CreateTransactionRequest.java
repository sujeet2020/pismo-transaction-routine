package com.pismo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CreateTransactionRequest {

    @JsonProperty("account_id")
    @NotNull(message = "account_id is required")
    private Long accountId;

    @JsonProperty("operation_type_id")
    @NotNull(message = "operation_type_id is required")
    private Integer operationTypeId;

    @JsonProperty("amount")
    @Min(value = 0, message = "amount must be non-negative")
    private double amount;

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public Integer getOperationTypeId() {
        return operationTypeId;
    }

    public void setOperationTypeId(Integer operationTypeId) {
        this.operationTypeId = operationTypeId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
