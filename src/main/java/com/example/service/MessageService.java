package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Service;

import com.example.entity.Message;
import com.example.repository.AccountRepository;
import com.example.repository.MessageRepository;

@Service
public class MessageService {

    private final MessageRepository messageRepo;
    private final AccountRepository accountRepo;

    @Autowired
    public MessageService(MessageRepository messageRepo, AccountRepository accountRepo)
    {
        this.messageRepo = messageRepo;
        this.accountRepo = accountRepo;
    }


    public Message createNewMessage(Message msg)
    {//USE FINAL INT ONE = 1;
        if(msg.getMessageText().length() < 1 || msg.getMessageText().length() >= 255)//just >255?
            return null;
        if(accountRepo.findById(msg.getPostedBy()) == null)
            return null;
        return messageRepo.save(msg);
    }


    public List<Message> getAllMessages()
    {
        return messageRepo.findAll();
    }


    public Message getMessageById(int id)
    {
        Optional<Message> optMsg = messageRepo.findById(id);
        if(optMsg.isPresent())
            return optMsg.get();
        return null;
    }


    public List<Message> getMessagesByAccountId(int acctId)
    {
        return messageRepo.findAllMessageByPostedBy(acctId);
    }

    public int deleteMessage(int msgId)
    {
        return messageRepo.deleteById(msgId);
    }


    public int updateMessage(int msgId, String txt)
    {
        final int FAILED = -1;
        final int MIN_LENGTH = 1;
        final int MAX_LENGTH = 255;
        if(txt.length() < MIN_LENGTH || txt.length() > MAX_LENGTH)//USE FINAL INTS
            return FAILED;
        return messageRepo.updateById(msgId, txt);
    }
}
