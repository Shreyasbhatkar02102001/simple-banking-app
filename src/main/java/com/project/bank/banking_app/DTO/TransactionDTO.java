package com.project.bank.banking_app.DTO;

import java.time.LocalDateTime;

public record TransactionDTO(Long id,
                             Long accountId,
                             Double amount,
                             String transactionType,
                             LocalDateTime timeStamp) {
}
