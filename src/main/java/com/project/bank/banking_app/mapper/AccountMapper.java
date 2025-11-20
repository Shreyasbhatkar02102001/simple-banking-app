package com.project.bank.banking_app.mapper;

import com.project.bank.banking_app.DTO.AccountDTO;
import com.project.bank.banking_app.constant.AppConstants;
import com.project.bank.banking_app.entity.Account;

public class AccountMapper {

    public static Account mapToAccount(AccountDTO accountDTO) {

        Account account = new Account(
                accountDTO.id(),
                accountDTO.accountHolderName(),
                accountDTO.balance()
        );

        return account;
    }

    public static AccountDTO mapToAccountDTO(Account account){

        AccountDTO savedAccountDTO =   new AccountDTO(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );

        return savedAccountDTO;
    }
}
