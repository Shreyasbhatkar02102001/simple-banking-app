package com.project.bank.banking_app.controller;

import com.project.bank.banking_app.DTO.AccountDTO;
import com.project.bank.banking_app.DTO.TransferFundDTO;
import com.project.bank.banking_app.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/new")
    public ResponseEntity<AccountDTO> addAccount(@RequestBody AccountDTO accountDTO){
        return new ResponseEntity<>(accountService.createAccount(accountDTO), HttpStatus.CREATED);
    }

    // Get Account REST API
    @GetMapping("/{id}")
    public ResponseEntity<AccountDTO> getAccountById(@PathVariable Long id){
        AccountDTO accountDto = accountService.getAccountById(id);
        return ResponseEntity.ok(accountDto);
    }

    // Deposit REST API
    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountDTO> deposit(@PathVariable Long id,
                                              @RequestBody Map<String, Double> request){

        Double amount = request.get("amount");
        AccountDTO accountDto = accountService.deposit(id, amount);
        return ResponseEntity.ok(accountDto);
    }

    // Withdraw REST API
    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountDTO> withdraw(@PathVariable Long id,
                                               @RequestBody Map<String, Double> request){

        double amount = request.get("amount");
        AccountDTO accountDto = accountService.withdraw(id, amount);
        return ResponseEntity.ok(accountDto);
    }

    // Get All Accounts REST API
    @GetMapping
    public ResponseEntity<List<AccountDTO>> getAllAccounts(){
        List<AccountDTO> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
    }

    // Delete Account REST API
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
        accountService.deleteAccount(id);
        return ResponseEntity.ok("Account is deleted successfully!");
    }

    // Transfer Fund REST API
    @PostMapping("/transfer")
    public ResponseEntity<String> transferFund(@RequestBody TransferFundDTO transferFundDTO){
        accountService.transferFunds(transferFundDTO);
        return ResponseEntity.ok("Transfer Successfull!");
    }

//    @GetMapping("/get/{id}")
//    public ResponseEntity<AccountDTO> getAccount(@PathVariable("id") Long accountId){
//        AccountDTO acc = accountService.getAccountDetail(accountId);
//        return ResponseEntity.ok(acc);
//    }
//
//    @GetMapping("/get/list")
//    public ResponseEntity<List<AccountDTO>> getAllAccount(){
//        List<AccountDTO> accList = accountService.getAllAccountDetails();
//        return ResponseEntity.ok(accList);
//    }
//
//    @PostMapping("/delete/{id}")
//    public ResponseEntity<String> deleteAccount(@PathVariable("id") Long accountId){
//        if (accountId == null){
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
//        String response = accountService.deleteAccountDetail(accountId);
//        return ResponseEntity.ok(response);
//    }
//
//    @PostMapping("/deposit")
//    public ResponseEntity<Void> depositAmountInAccount(@RequestBody AccountDTO accountDTO){
//        accountService.depositeAmount(accountDTO);
//        return new ResponseEntity<>(HttpStatus.OK);
//    }
//
//    @PostMapping("/withdraw")
//    public ResponseEntity<Void> withdrawAmountInAccount(@RequestBody AccountDTO accountDTO){
//        accountService.withdrawAmount(accountDTO);
//        return new ResponseEntity<>(HttpStatus.OK);
//    }


}
