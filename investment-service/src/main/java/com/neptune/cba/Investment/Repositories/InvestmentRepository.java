package com.neptune.cba.Investment.Repositories;

import com.neptune.cba.Investment.Entiies.Investment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
@Repository
public interface InvestmentRepository  extends JpaRepository <Investment, Long> {


    Page<Investment> findByTrandateBetween (Date from, Date to, Pageable pageable);
    Page<Investment> findBySettlementAccountLikeOrFullnameLikeOrAccountNumberLike(String fullNamePattern, String settlementAccountPattern,String accountNumberPattern, Pageable pageable);
//    Page<Investment> findAll (Pageable pageable);
    Page<Investment> findByInvestmentReasonOrSettlementAccount (String investmentReason, String settlementAccount, Pageable pageable);
    Page<Investment> findByInvestmentReasonOrSettlementAccountAndTrandateBetween (String investmentReason, String settlementAccount, Date from, Date to,Pageable pageable);

    Investment findBySettlementAccountAndAccountNumber (String settlementAccount, String accountNumber);

    Investment findByAccountNumber(String accountNumber);
    List<Investment> findByStatus(Investment.Status status);
    Page<Investment> findByCustomerId(String customerId, Pageable pageable);
    Page<Investment> findByCustomerIdAndInvestmentReason(String customerId, String investmentReason, Pageable pageable);

    Page<Investment> findByCustomerIdAndTrandateBetween(String customerId, Date from, Date to, Pageable pageable);

    Page<Investment> findByCustomerIdAndAndInvestmentReasonAndTrandateBetween(String customerId, String investmentReason,Date from, Date to, Pageable pageable);

}
