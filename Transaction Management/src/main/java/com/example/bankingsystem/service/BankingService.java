package com.example.bankingsystem.service;

import com.example.bankingsystem.dao.AccountDAO;
import com.example.bankingsystem.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankingService {

    @Autowired
    private AccountDAO accountDAO;

    @Transactional
    public void transferMoney(int fromId, int toId, double amount) {
        Account sender = accountDAO.getAccountById(fromId);
        Account receiver = accountDAO.getAccountById(toId);

        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance!");
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        accountDAO.updateAccount(sender);
        accountDAO.updateAccount(receiver);

        System.out.println("✅ Transaction successful! ₹" + amount + " transferred.");
    }
}
