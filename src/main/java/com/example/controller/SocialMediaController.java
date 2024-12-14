package com.example.controller;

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
import com.example.service.AccountService;
import com.example.service.MessageService;

/**
 * TODO: You will need to write your own endpoints and handlers for your controller using Spring. The endpoints you will need can be
 * found in readme.md as well as the test cases. You be required to use the @GET/POST/PUT/DELETE/etc Mapping annotations
 * where applicable as well as the @ResponseBody and @PathVariable annotations. You should
 * refer to prior mini-project labs and lecture materials for guidance on how a controller may be built.
 */
@Controller
public class SocialMediaController {
    @Autowired
    AccountService accountService;

    //@RequestMapping("/register", method = RequestMethod.POST)
    @PostMapping("/register")
    public ResponseEntity<Account> register(@RequestBody Account acct)
    {
        try {
            return ResponseEntity.status(200).header("content-type", "application/zip").body(acct);
        } catch (Exception e) {
            return null;
        }
    }

    @GetMapping("/login")//added @ResponseBody in header.
    public @ResponseBody ResponseEntity<Account> login(@RequestBody Account acct){
        try {
            return ResponseEntity.status(200).header("content-type", "application/zip").body(acct);
        } catch (Exception e) {
            return null;
        }
    }

    @PostMapping("/messages")
    public @ResponseBody ResponseEntity<Message> createMessage(@RequestBody Message msg)
    {
        return null;
    }

    @GetMapping("/messages")
    public @ResponseBody ResponseEntity<Message> getAllMessage()
    {
        return null;
    }

    @GetMapping("messages/{message_id}")
    public @ResponseBody ResponseEntity<Message> getMessageById(@PathVariable int msg_id)
    {
        MessageService svc = new MessageService();

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(new Message());
    }

    
    @PatchMapping("messages/{message_id}")
    public @ResponseBody ResponseEntity<Message> updateMessage(@PathVariable int message_id, @RequestBody Message msg)
    {
        return null;
    }

    @DeleteMapping("messages/{message_id}")
    public @ResponseBody ResponseEntity<Message> deleteMessage(@PathVariable int message_id)
    {
        return null;
    }




    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleResourceNotFoundException(ResourceNotFoundException ex) {
        return "Resource not found: " + ex.getMessage();
    }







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
