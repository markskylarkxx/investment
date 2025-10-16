package com.neptune.cba.Investment.Repositories;

import com.neptune.cba.Investment.Entiies.DisburstRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DisburseRequestRepository extends JpaRepository<DisburstRequest ,Long> {

}
