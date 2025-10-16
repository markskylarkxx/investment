package com.neptune.cba.Investment.Repositories;

import com.neptune.cba.Investment.Entiies.InvestmentAccruals;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface InvestmentAccrualsRepository extends JpaRepository<InvestmentAccruals, Long> {

    List<InvestmentAccruals> findByTdaccount(String tdaccount);
    List<InvestmentAccruals> findByAccount(String account);

    Page<InvestmentAccruals> findByValuedate(Date valudate, Pageable pageable);




    @Query("SELECT SUM(i.amount) FROM InvestmentAccruals i WHERE i.tdaccount = :tdaccount")
    Double accruedInterest(String tdaccount);

}
