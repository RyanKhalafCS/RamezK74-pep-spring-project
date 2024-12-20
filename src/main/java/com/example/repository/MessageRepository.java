package com.example.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.entity.Account;
import com.example.entity.Message;

@Repository
public interface MessageRepository extends JpaRepository<Message, Integer> {

    public List<Message> findAllMessageByPostedBy(int acctId);

    @Modifying
    @Query("DELETE FROM Message WHERE messageId = :id")
    public int deleteById(@Param("id") int msgId);

    @Transactional
    @Modifying
    @Query("UPDATE Message m SET m.messageText = :txt WHERE m.messageId = :id")
    public int updateById(@Param("id") int msgId, @Param("txt") String msgTxt);
}