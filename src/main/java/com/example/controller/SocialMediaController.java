package com.example.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Account;
import com.example.entity.Message;
import com.example.exception.DuplicateUserException;
import com.example.service.AccountService;
import com.example.service.MessageService;


@RestController //CONTAINS BOTH @Controller AND @ResponseBody.
public class SocialMediaController {
    AccountService accountService;
    MessageService messageService;

    public SocialMediaController(AccountService accountService, MessageService messageService)
    {
        this.accountService = accountService;
        this.messageService = messageService;
    }


    /*
     * 
     */
    @PostMapping("/register")
    public ResponseEntity<Account> register(@RequestBody Account acct)
    {
        try
        {
            Account newUser = accountService.getAccountByUsername(acct.getUsername());
            if(newUser != null)
                throw new DuplicateUserException();
            newUser = accountService.register(acct);
            return ResponseEntity.status(200).body(newUser);
        } catch (DuplicateUserException d) {
            return ResponseEntity.status(409).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(null);
        }
    }

    /*
     * 
     */
    @PostMapping("/login")
    public ResponseEntity<Account> login(@RequestBody Account acct){
        try {
            Account user = accountService.login(acct);
            if(user == null)
                throw new Exception();
            return ResponseEntity.status(200).body(user);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(null);
        }
    }

    /*
     * 
     */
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

    /*
     * 
     */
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
    public ResponseEntity<Message> getMessageById(@PathVariable int msgId)
    {
        Message msg = messageService.getMessageById(msgId);
        return ResponseEntity.status(200).body(msg);
    }

    /*
     * 
     */
    @PatchMapping("/messages/{msgId}")
    public ResponseEntity<Integer> updateMessage(@PathVariable int msgId, @RequestBody String txt)
    {
        try {
            final int UPDATE_SUCCESS = 1;
            final int HEAD_OFFSET = 17;
            final int TAIL_OFFSET = 2;
            String txtString = txt.substring(HEAD_OFFSET, txt.length() - TAIL_OFFSET);
            int rowsUpdated = messageService.updateMessage(msgId, txtString);
            if(rowsUpdated != UPDATE_SUCCESS)
                throw new Exception();
            return ResponseEntity.status(200).body(rowsUpdated);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(null);
        }
    }

    /*
     * 
     */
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

    /*
     * 
     */
    @GetMapping("/accounts/{acctId}/messages")
    public ResponseEntity<List<Message>> getMessagesByUser(@PathVariable int acctId)
    {
        List<Message> msgs = messageService.getMessagesByAccountId(acctId);
        return ResponseEntity.status(200).body(msgs);
    }
}
