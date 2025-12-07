package com.pismo.controller;

import com.pismo.dto.CreateTransactionRequest;
import com.pismo.dto.TransactionResponse;
import com.pismo.model.Transaction;
import com.pismo.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse create(@Valid @RequestBody CreateTransactionRequest request) {
        Transaction transaction = service.createTransaction(
                request.getAccountId(),
                request.getOperationTypeId(),
                request.getAmount()
        );
        return new TransactionResponse(transaction);
    }
}
