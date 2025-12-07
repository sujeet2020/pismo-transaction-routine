package com.pismo.controller;

import com.pismo.dto.AccountResponse;
import com.pismo.dto.CreateAccountRequest;
import com.pismo.model.Account;
import com.pismo.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse create(@Valid @RequestBody CreateAccountRequest request) {
        Account account = service.createAccount(request.getDocumentNumber());
        return new AccountResponse(account);
    }

    @GetMapping("/{accountId}")
    public AccountResponse get(@PathVariable("accountId") Long accountId) {
        Account account = service.getAccount(accountId);
        return new AccountResponse(account);
    }

}
