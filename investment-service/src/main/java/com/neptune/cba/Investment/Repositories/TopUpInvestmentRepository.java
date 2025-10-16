package com.neptune.cba.Investment.Repositories;

import com.neptune.cba.Investment.Entiies.TopUpInvestment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TopUpInvestmentRepository extends JpaRepository<TopUpInvestment, Long> {

    TopUpInvestment findByTdAccount(String tdAccount);
}
