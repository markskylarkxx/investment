package com.neptune.cba.Investment.Repositories;

import com.neptune.cba.Investment.Entiies.UpdateInvestment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UpdateInvestmentRepository extends JpaRepository<UpdateInvestment, Long> {

    UpdateInvestment findByTdAccount(String tdAccount);
}
