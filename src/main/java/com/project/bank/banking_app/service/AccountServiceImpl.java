package com.project.bank.banking_app.service;

import com.project.bank.banking_app.DTO.AccountDTO;
import com.project.bank.banking_app.DTO.TransferFundDTO;
import com.project.bank.banking_app.constant.AppConstants;
import com.project.bank.banking_app.entity.Account;
import com.project.bank.banking_app.exception.AccountException;
import com.project.bank.banking_app.mapper.AccountMapper;
import com.project.bank.banking_app.repository.AccountRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Slf4j
@Service
public class AccountServiceImpl  implements   AccountService{

    private AccountRepository accountRepository;

    private TransactionServiceImpl transactionService;

    public AccountServiceImpl(AccountRepository accountRepository,
                              TransactionServiceImpl transactionService) {
        this.accountRepository = accountRepository;
        this.transactionService = transactionService;
    }

    @Override
    public AccountDTO createAccount(AccountDTO accountDTO) {

        Account account = AccountMapper.mapToAccount(accountDTO);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDTO(savedAccount);
    }

    @Override
    public AccountDTO getAccountById(Long id) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(() -> new AccountException("Account does not exists"));
        return AccountMapper.mapToAccountDTO(account);
    }

    @Override
    public AccountDTO deposit(Long id, double amount) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(() -> new AccountException("Account does not exists"));

        double total = account.getBalance() + amount;
        account.setBalance(total);
        Account savedAccount = accountRepository.save(account);
        // save in transaction logs
        transactionService.saveTransaction(id, amount, AppConstants.TRANSACTION_TYPE_DEPOSIT);
        return AccountMapper.mapToAccountDTO(savedAccount);
    }

    @Override
    public AccountDTO withdraw(Long id, double amount) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(() -> new AccountException("Account does not exists"));

        if(account.getBalance() < amount){
            throw new AccountException("Insufficient amount");
        }

        double total = account.getBalance() - amount;
        account.setBalance(total);
        Account savedAccount = accountRepository.save(account);

        // save in transaction logs
        transactionService.saveTransaction(id, amount, AppConstants.TRANSACTION_TYPE_WITHDRAW);

        return AccountMapper.mapToAccountDTO(savedAccount);
    }

    @Override
    public List<AccountDTO> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();
        return accounts.stream().map((account) -> AccountMapper.mapToAccountDTO(account))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAccount(Long id) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(() -> new AccountException("Account does not exists"));

        accountRepository.deleteById(id);
    }

    @Transactional
    @Override
    public void transferFunds(TransferFundDTO transferFundDTO) {

        // Retrieve amount from account
        Account accountFrom = accountRepository
                .findById(transferFundDTO.fromAccountId())
                .orElseThrow(() -> new AccountException("Account does not exists"));

        if(accountFrom.getBalance() < transferFundDTO.amount()){
            throw new AccountException("Insufficient amount");
        }

        // debit the amount from account
        double total = accountFrom.getBalance() - transferFundDTO.amount();
        accountFrom.setBalance(total);
        accountRepository.save(accountFrom);

        // save in transaction logs
        transactionService.saveTransaction(accountFrom.getId(), transferFundDTO.amount(), AppConstants.TRANSACTION_TYPE_TRANSFER);

        // Retrieve the account
        Account accountTo = accountRepository
                .findById(transferFundDTO.fromAccountId())
                .orElseThrow(() -> new AccountException("Account does not exists"));

        // credit the amount to account
        total = accountTo.getBalance() + transferFundDTO.amount();
        accountTo.setBalance(total);
        accountRepository.save(accountTo);

    }

//    @Override
//    public AccountDTO getAccountDetail(Long accountId) {
//
//        Optional<Account> accountOptional = accountRepository.findById(accountId);
//        if (accountOptional.isEmpty()){
//            log.error("Account is not present by given id : {} ", accountId);
//            return new AccountDTO(AppConstants.STATUS_ERROR,
//                    ErrorConstants.ERROR_ACCOUNT_DETAILS_NOT_FOUND,
//                    ErrorConstants.ERMSG_ACCOUNT_DETAILS_NOT_FOUND);
//        }
//        AccountDTO response =  AccountMapper.mapToAccountDTO(accountOptional.get());
//        log.info("response : {} ", response);
//        response.setStatusCode(AppConstants.STATUS_OK);
//        return response;
//    }
//
//    @Override
//    public List<AccountDTO> getAllAccountDetails() {
//
//        List<AccountDTO> responseList = new ArrayList<>();
//        List<Account> accountList = accountRepository.findAll();
//        if (accountList.isEmpty()){
//            log.error("No Account is not present");
//            return responseList;
//        }
//
//        for (Account singleAccount : accountList){
//             responseList.add(AccountMapper.mapToAccountDTO(singleAccount));
//        }
//        return responseList;
//    }
//
//    @Override
//    public String deleteAccountDetail(Long accountId) {
//        accountRepository.deleteById(accountId);
//        return new String("Delete account details of "+accountId);
//    }
//
//    @Override
//    public void depositeAmount(AccountDTO accountDTO) {
//
//        int updatedAccount = accountRepository.depositAmountInAccount(accountDTO.getId(),
//                                                                                accountDTO.getBalance());
//    }
//
//    @Override
//    public void withdrawAmount(AccountDTO accountDTO) {
//
//        int updatedAccount =  accountRepository.withdrawAmountInAccount(accountDTO.getId(),
//                accountDTO.getBalance());
//    }
}
