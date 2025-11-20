package com.project.bank.banking_app.repository;

import com.project.bank.banking_app.entity.Account;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AccountRepository extends JpaRepository<Account, Long> {

    @Transactional
    @Modifying
    @Query("UPDATE Account u SET u.balance = u.balance + :deposit WHERE u.id = :id")
    int depositAmountInAccount(@Param("id") Long id, @Param("deposit") Double deposit);

    @Transactional
    @Modifying
    @Query("UPDATE Account u SET u.balance = u.balance - :withdraw WHERE u.id = :id")
    int withdrawAmountInAccount(@Param("id") Long id, @Param("withdraw") Double withdraw);

}
