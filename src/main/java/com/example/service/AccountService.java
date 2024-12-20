package com.example.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.repository.AccountRepository;
import com.example.entity.Account;

@Service
public class AccountService
{
    private final AccountRepository accountRepo;

    @Autowired
    public AccountService(AccountRepository accountRepo){
        this.accountRepo = accountRepo;
    }

    /*
     * 
     */
    public Account getAccountByUsername(String username)
    {
        Optional<Account> optAccount = accountRepo.getAccountByUsername(username);
        if(optAccount.isPresent())
            return optAccount.get();
        return null;
    }
    
    /*
     * 
     */
    public Account register(Account account)
    {
        return accountRepo.save(account);
    }

    /*
     * 
     */
    public Account login(Account account)
    {
        return accountRepo.findAccountByUsernameAndPassword(account.getUsername(), account.getPassword());
    }
}
