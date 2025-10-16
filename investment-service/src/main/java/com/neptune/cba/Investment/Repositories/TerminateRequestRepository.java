package com.neptune.cba.Investment.Repositories;

import com.neptune.cba.Investment.Entiies.Investment;
import com.neptune.cba.Investment.Entiies.TerminateRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TerminateRequestRepository extends JpaRepository<TerminateRequest, Long> {

}
