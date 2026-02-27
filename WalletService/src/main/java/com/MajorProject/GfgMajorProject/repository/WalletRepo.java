package com.MajorProject.GfgMajorProject.repository;

import com.MajorProject.GfgMajorProject.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

//run this code in your local and see if kafka producer and consumer
//are working for you
public interface WalletRepo extends JpaRepository<Wallet,Integer> {
     Wallet findByUserId(Integer userId);

     //given a userId, and i need to update their balance

     //userId amount
     //go to wallet table
     //find record for this user
     //update balance to be balance+amount
     //nativeQuery = true means a proper sql query
     @Transactional
     @Modifying
     @Query(value = "update Wallet w set w.balance = w.balance + :amount where w.userId = :userId")
     void updateWallet( Integer userId, Double amount);
}
