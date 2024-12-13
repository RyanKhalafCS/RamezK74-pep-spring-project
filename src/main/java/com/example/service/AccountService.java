package com.example.service;

import org.springframework.stereotype.Service;

@Service
public class AccountService
{

    //
    public Account register(Account account)
    {//JUST USE APPLICATIONCONTEXT
        ApplicationContext context = new AnnotationConfigApplicationContext(AccountServiceConfig.class);
        AccountService svc = (AccountService) context.getBean(AccountService.class); //javaContext.getBean(acc.class); NO CAST?
    }
}
