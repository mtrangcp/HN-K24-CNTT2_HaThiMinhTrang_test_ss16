package com.btvn.test.service;

import com.btvn.test.model.Wallet;
import com.btvn.test.repository.TransactionHistoryRepository;
import com.btvn.test.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;

import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository walletRepository;
    private final TransactionHistoryRepository transactionHistoryRepository;

    public WalletService(WalletRepository walletRepository,
                         TransactionHistoryRepository transactionHistoryRepository) {
        this.walletRepository = walletRepository;
        this.transactionHistoryRepository = transactionHistoryRepository;
    }

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {

        Wallet from = walletRepository.findById(fromWalletId).orElseThrow();
        Wallet to = walletRepository.findById(toWalletId).orElseThrow();

        from.setBalance(from.getBalance().subtract(amount));

        if (true) {
            throw new RuntimeException("Có lỗi !");
        }

        to.setBalance(to.getBalance().add(amount));

        walletRepository.save(from);
        walletRepository.save(to);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("LOG: " + message);
    }
}
