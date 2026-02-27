package com.MajorProject.GfgMajorProject.controller;

import com.MajorProject.GfgMajorProject.model.Wallet;
import com.MajorProject.GfgMajorProject.repository.WalletRepo;
import com.MajorProject.GfgMajorProject.service.WalletServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//get wallet details given a contact number
@RestController
@RequestMapping("/wallets")
public class WalletController {

    @Autowired
    private WalletServiceImpl walletService;

    @Autowired
    private WalletRepo walletRepo;


    @GetMapping
    public Wallet getWallet(@RequestParam("userId") Integer userId){
        return walletService.getWalletByContactNo(userId);
    }

    //testting controller
    @GetMapping("/updateBalance")
    public Double updateWallet(@RequestParam("userId") Integer senderId,@RequestParam("amount") Double amount){
        walletRepo.updateWallet(senderId,amount);
        Wallet currentWallet = walletRepo.findByUserId(senderId);
        return currentWallet.getBalance();

    }
}
