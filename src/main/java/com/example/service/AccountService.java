package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Service;

import com.example.repository.AccountRepository;
import com.example.config.AccountConfig;
import com.example.entity.Account;

@Service
public class AccountService
{
    private final AccountRepository accountRepo;

    @Autowired
    public AccountService(AccountRepository accountRepo){
        this.accountRepo = accountRepo;
    }

    public Account getAccountByUsername(String username)
    {
        return accountRepo.getAccountByUsername(username).get();
    }
    //
    public Account register(Account account)
    {//JUST USE APPLICATIONCONTEXT
        //AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AccountConfig.class);
        //AccountService svc = (AccountService) context.getBean(AccountService.class); //javaContext.getBean(acc.class); NO CAST?
        //context.close();
        return accountRepo.save(account);
    }

    public Account login(Account account)
    {//JUST USE APPLICATIONCONTEXT
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AccountConfig.class);
        AccountService svc = (AccountService) context.getBean(AccountService.class); //javaContext.getBean(acc.class); NO CAST?

        context.close();
        return null;
    }
    
}
