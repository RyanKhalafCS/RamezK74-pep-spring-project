package com.example.service;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Service;

import com.example.config.AccountConfig;
import com.example.entity.Message;

@Service
public class MessageService {



    public Message createNewMessage(Message account)
    {//JUST USE APPLICATIONCONTEXT
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AccountConfig.class);
        AccountService svc = (AccountService) context.getBean(AccountService.class); //javaContext.getBean(acc.class); NO CAST?

        context.close();
        return null;
    }
}
