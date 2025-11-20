package com.project.bank.banking_app.service;

import com.project.bank.banking_app.DTO.AccountDTO;
import com.project.bank.banking_app.DTO.TransferFundDTO;

import java.util.List;

public interface AccountService {

     public AccountDTO createAccount(AccountDTO accountDTO);

     AccountDTO getAccountById(Long id);

     AccountDTO deposit(Long id, double amount);

     AccountDTO withdraw(Long id, double amount);

     List<AccountDTO> getAllAccounts();

     void deleteAccount(Long id);

     void transferFunds(TransferFundDTO transferFundDTO);
}



//     public AccountDTO getAccountDetail(Long accountId);
//
//     public List<AccountDTO> getAllAccountDetails();
//
//     public String deleteAccountDetail(Long accountId);
//
//     public void depositeAmount(AccountDTO accountDTO);
//
//     public void  withdrawAmount(AccountDTO accountDTO);
