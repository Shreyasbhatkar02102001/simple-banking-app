package com.project.bank.banking_app.DTO;

public record TransferFundDTO(Long fromAccountId,
                              Long toAccountId,
                              double amount) {
}
