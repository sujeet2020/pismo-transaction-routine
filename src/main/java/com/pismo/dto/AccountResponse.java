package com.pismo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pismo.model.Account;

public class AccountResponse {

    @JsonProperty("account_id")
    private Long accountId;

    @JsonProperty("document_number")
    private String documentNumber;

    public AccountResponse(Account account) {
        this.accountId = account.getAccountId();
        this.documentNumber = account.getDocumentNumber();
    }

    public Long getAccountId() {
        return accountId;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }
}
