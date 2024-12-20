package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.example.entity.Account;
import com.example.entity.Message;
import com.example.exception.DuplicateUserException;
import com.example.service.AccountService;
import com.example.service.MessageService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mysql.cj.Messages;

import javafx.application.Application;

/**
 * TODO: You will need to write your own endpoints and handlers for your controller using Spring. The endpoints you will need can be
 * found in readme.md as well as the test cases. You be required to use the @GET/POST/PUT/DELETE/etc Mapping annotations
 * where applicable as well as the @ResponseBody and @PathVariable annotations. You should
 * refer to prior mini-project labs and lecture materials for guidance on how a controller may be built.
 */
@Controller
@ResponseBody //Enables returning of standard objects rather than HTTP. The standard objects will then be serialized into the http body
//@RequestMapping("/api/users")
public class SocialMediaController {
    AccountService accountService;
    MessageService messageService;

    public SocialMediaController(AccountService accountService, MessageService messageService)
    {
        this.accountService = accountService;
        this.messageService = messageService;
    }


    @PostMapping("/register")
    public ResponseEntity<Account> register(@RequestBody Account acct)
    {
        try
        {
            Account newUser = accountService.getAccountByUsername(acct.getUsername());
            if(newUser != null)
                throw new DuplicateUserException();
            newUser = accountService.register(acct);
            //if(newUser == null)
            //    throw new Exception();
            return ResponseEntity.status(200).body(newUser); //.status(HttpStatus.ACCEPTED).header("content-type", "application/zip")
        } catch (DuplicateUserException d) {
            return ResponseEntity.status(409).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(null);
        }
    }

    @PostMapping("/login")//added @ResponseBody in header.
    //@ResponseBody //typically used on a class level
    public /*@ResponseBody*/ ResponseEntity<Account> login(@RequestBody Account acct){
        try {
            Account user = accountService.login(acct);
            if(user == null)
                throw new Exception();
            return ResponseEntity.status(200).body(user);              //header("content-type", "application/zip").body(acct);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(null);
        }
    }

    @PostMapping("/messages")
    public ResponseEntity<Message> createMessage(@RequestBody Message msg)
    {
        try {
            Message newMsg = messageService.createNewMessage(msg);
            if (newMsg == null)
                throw new Exception();
            return ResponseEntity.status(200).body(newMsg);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(null);
        }
    }

    @GetMapping("/messages")
    public ResponseEntity<List<Message>> getAllMessage()
    {
        List<Message> msgs = messageService.getAllMessages();
        return ResponseEntity.status(200).body(msgs);
    }

    /*
     * 
     */
    @GetMapping("/messages/{msgId}")
    public @ResponseBody ResponseEntity<Message> getMessageById(@PathVariable int msgId)
    {
        Message msg = messageService.getMessageById(msgId);
        return ResponseEntity.status(200).body(msg);//ResponseEntity.status(HttpStatus.ACCEPTED).body(new Message());
    }

    
    @PatchMapping("/messages/{msgId}")
    public ResponseEntity<Integer> updateMessage(@PathVariable int msgId, @RequestBody String txt)
    {
        try {
            final int UPDATE_SUCCESS = 1;
            final int HEAD_OFFSET = 17;
            final int TAIL_OFFSET = 2;
            String str = txt.substring(HEAD_OFFSET, txt.length()-TAIL_OFFSET);
            int rowsUpdated = messageService.updateMessage(msgId, str);
            if(rowsUpdated != UPDATE_SUCCESS)
                throw new Exception();
            return ResponseEntity.status(200).body(rowsUpdated);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(null);
        }
    }

    @DeleteMapping("/messages/{msgId}")
    public ResponseEntity<Integer> deleteMessage(@PathVariable int msgId)
    {
        try {
            final int ZERO = 0;
            int rowsUpdated = messageService.deleteMessage(msgId);
            if(rowsUpdated == ZERO)
                throw new Exception();
            return ResponseEntity.status(200).body(rowsUpdated);
        } catch (Exception e) {
            return ResponseEntity.status(200).body(null);
        }
    }

    @GetMapping("/accounts/{acctId}/messages")
    public ResponseEntity<List<Message>> getMessagesByUser(@PathVariable int acctId)
    {
        try {//DO LIKE GETMSGBYID?
            List<Message> msgs = messageService.getMessagesByAccountId(acctId);
            if(msgs == null)
                throw new Exception();
            return ResponseEntity.status(200).body(msgs);
        } catch (Exception e) {
            return ResponseEntity.status(200).body(null);
        }
    }

/*
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleResourceNotFoundException(ResourceNotFoundException ex) {
        return "Resource not found: " + ex.getMessage();
    }*/







/*
    @Bean
    public void register(ApplicationContext ctx) {
        //return args -> {
            System.out.println("Let's inspect the beans provided by Spring Boot:");
            String[] beanNames = ctx.getBeanDefinitionNames();
            Arrays.sort(beanNames);
            for (String beanName : beanNames) {
                System.out.println(beanName);
            }
        //};
    }
        */
}
