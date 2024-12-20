package com.example.config;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.example.controller.SocialMediaController;
import com.example.entity.Account;
import com.example.entity.Message;
import com.example.repository.AccountRepository;
import com.example.repository.MessageRepository;
import com.example.service.AccountService;
import com.example.service.MessageService;

//@Configuration
//@ComponentScan(basePackages = "com.example")
public class AccountConfig {//implements InitializingBean, DisposableBean {
    
    /*
    @Bean (value = "request")// , initMethod = "init", destroyMethod = "destroy"
    public Account account()
    {
        return new Account();
    }


    @Bean (value = "request")
    public Message message()
    {
        return new Message();
    }



     @Bean (value = "singleton")
     public AccountService accountService(AccountRepository accountRepo)
     {
         return new AccountService(accountRepo);
     }
 
 
     @Bean (value = "singleton")
     public MessageService messageService(MessageRepository messageRepo)
     {
         return new MessageService(messageRepo);
     }
     */
}
