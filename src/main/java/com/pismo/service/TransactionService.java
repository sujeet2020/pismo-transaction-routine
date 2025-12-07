package com.pismo.service;

import com.pismo.exception.NotFoundException;
import com.pismo.model.*;
import com.pismo.repository.TransactionRepository;
import com.pismo.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepo;
    private final AccountRepository accountRepo;

    public TransactionService(TransactionRepository transactionRepo, AccountRepository accountRepo) {
        this.transactionRepo = transactionRepo;
        this.accountRepo = accountRepo;
    }

    public Transaction createTransaction(Long accountId, int operationTypeId, double amount) {

        Account account = accountRepo.findById(accountId)
                .orElseThrow(() -> new NotFoundException("Account not found: " + accountId));

        OperationType op = OperationType.fromId(operationTypeId);

        double finalAmount = amount * op.getMultiplier();

        Transaction tx = new Transaction(
                account,
                op,
                finalAmount
        );

        return transactionRepo.save(tx);
    }
}
