package com.example.demo.service;

import com.example.demo.dto.AccountRequest;
import com.example.demo.dto.AccountResponse;
import com.example.demo.entity.Account;
import com.example.demo.repository.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountResponse saveAccount(AccountRequest request) {
        Account account = new Account();
        account.setAccountName(request.accountName());
        account.setBalance(request.balance());
        return AccountResponse.fromEntity(accountRepository.save(account));
    }

    public List<AccountResponse> getAll() {
        return accountRepository.findAll()
                .stream()
                .map(AccountResponse::fromEntity)
                .toList();
    }

    public AccountResponse getAccountById(Integer id) {
        return AccountResponse.fromEntity(findAccountOrThrow(id));
    }

    public AccountResponse updatedAccount(Integer id, AccountRequest request) {
        Account account = findAccountOrThrow(id);
        account.setAccountName(request.accountName());
        account.setBalance(request.balance());
        return AccountResponse.fromEntity(accountRepository.save(account));
    }

    public void deletedAccount(Integer id) {
        accountRepository.delete(findAccountOrThrow(id));
    }

    private Account findAccountOrThrow(Integer id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account not found with id: " + id));
    }
}