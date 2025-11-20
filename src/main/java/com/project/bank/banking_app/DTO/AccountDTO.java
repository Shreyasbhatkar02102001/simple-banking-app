package com.project.bank.banking_app.DTO;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.project.bank.banking_app.constant.AppConstants;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@JsonInclude(JsonInclude.Include.NON_NULL)
//public class AccountDTO extends ResponseDTO{
//
//    @JsonProperty("id")
//    private Long id;
//
//    @JsonProperty("accountHolderName")
//    private String accountHolderName;
//
//    @JsonAlias({"deposit","withdraw"})
//    @JsonProperty("balance")
//    private Double balance;
//
//    public AccountDTO(Double balance, String accountHolderName) {
//        super();
//        this.balance = balance;
//        this.accountHolderName = accountHolderName;
//    }
//
//    public AccountDTO(int statusCode) {
//        super(statusCode);
//    }
//
//    public AccountDTO(int statusCode, String errorCode, String errorMessage) {
//        super(statusCode, errorCode, errorMessage);
//    }
//}

public  record AccountDTO(Long id,
                          String accountHolderName,
                          Double balance) {
}
