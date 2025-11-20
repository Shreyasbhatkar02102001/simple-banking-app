package com.project.bank.banking_app.service;

import com.project.bank.banking_app.DTO.TransactionDTO;

import java.io.ByteArrayInputStream;
import java.util.List;

public interface TransactionService {

    void saveTransaction(Long accountId ,double amount, String transactionType);

    List<TransactionDTO> getAllAccountTransactions(Long accountId);

    ByteArrayInputStream exportTransactionsCsv(Long accountId);

    ByteArrayInputStream exportTransactionsPdf(Long accountId);
}
