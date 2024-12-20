package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Service;

import com.example.entity.Message;
import com.example.repository.MessageRepository;

@Service
public class MessageService {

    private final MessageRepository messageRepo;

    @Autowired
    public MessageService(MessageRepository messageRepo)
    {
        this.messageRepo = messageRepo;
    }


    public Message createNewMessage(Message account)
    {//JUST USE APPLICATIONCONTEXT
        /*
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AccountConfig.class);
        AccountService svc = (AccountService) context.getBean(AccountService.class); //javaContext.getBean(acc.class); NO CAST?

        context.close();
        return null;
         */
        return null;
    }


    public List<Message> getAllMessages()
    {
        return messageRepo.findAll();
    }


    public Message getMessageById(int id)
    {
        return messageRepo.getById(id);
    }


    public List<Message> getMessagesByAccountId(int acctId)
    {
        return messageRepo.findAllMessageByAccountId(acctId);
    }
}
