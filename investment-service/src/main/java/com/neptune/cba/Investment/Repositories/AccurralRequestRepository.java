package com.neptune.cba.Investment.Repositories;


import com.neptune.cba.Investment.Entiies.AccurralRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccurralRequestRepository extends JpaRepository<AccurralRequest, Long> {

     AccurralRequest findByRequestId(String requestId);
}
