package com.pismo.service;

import com.pismo.exception.NotFoundException;
import com.pismo.model.Account;
import com.pismo.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private final AccountRepository repo;

    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    public Account createAccount(String documentNumber) {
        return repo.save(new Account(documentNumber));
    }

    public Account getAccount(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Account not found: " + id));
    }
}
