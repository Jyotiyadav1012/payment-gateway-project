package com.MajorProject.GfgMajorProject.service;

import com.MajorProject.GfgMajorProject.dto.WalletDto;
import com.MajorProject.GfgMajorProject.model.Wallet;
import com.MajorProject.GfgMajorProject.repository.WalletRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class WalletServiceImpl {
    @Autowired
    private WalletRepo walletRepo;

    @Value("${wallet.start.balance}")
    private Double startBalance;

    public Wallet addWallet(WalletDto walletDto){
        Wallet wallet = Wallet.builder()
                .userId(walletDto.getUserId())
                .balance(startBalance)
                .build();

        return walletRepo.save(wallet);
    }

    public Wallet getWalletByContactNo(Integer userId) {
        return walletRepo.findByUserId(userId);
    }
}
