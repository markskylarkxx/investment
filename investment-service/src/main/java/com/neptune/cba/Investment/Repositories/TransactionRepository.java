package com.neptune.cba.Investment.Repositories;

import com.neptune.cba.Investment.Entiies.Transaction;

//import com.neptune.grpc.entities.TransactionType;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;


public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccountnumber(String accountnumber);
  //  List<Transaction> findByAccountnumberAndValuedate(String accountnumber, Date valuedate);

    List<Transaction> findByAccountnumberAndTrandateBetween(String accountnumber, Date from, Date to);
    List<Transaction> findByAccountnumberAndTrandateBetweenAndTransactionType(String accountnumber, Date from, Date to, Transaction.TransactionType transactionType);

    Page<Transaction> findByAccountnumberAndTrandateBetweenOrderByIdDesc(String accountnumber, Date from, Date to, Pageable pageable);
    Page<Transaction> findByAccountnumberAndNarrationAndTrandateBetweenOrderByIdDesc(String accountnumber, String narration, Date from, Date to, Pageable pageable);
    Page<Transaction> findByNarrationContainingAndTrandateBetween(String narration, Date from, Date to, Pageable pageable);
    List<Transaction> findByAccountnumberAndTranamountLessThan(String accountNumber, double tranamount);

    List<Transaction>  findByAccountnumberAndTranamountLessThanAndValuedate(String accountnumber, double tranamount, Date valuedate);
    List<Transaction>  findByAccountnumberAndTranamountGreaterThanAndValuedate(String accountnumber, double tranamount, Date valuedate);
    List<Transaction> findByAccountnumberAndTranamountGreaterThan(String accountNumber, double tranamount);

    List<Transaction> findByAccountnumberAndNarration(String accountnumber, String narration);

    // for dashbaord

    List<Transaction> findByTrandate(Date transdate);
    List<Transaction> TrandateBetween(Date from, Date to);
    List<Transaction> findByTrandateBetweenAndTransactionType(Date from, Date to, Transaction.TransactionType transactionType);








}
