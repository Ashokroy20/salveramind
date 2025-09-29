package com.solverminds.nova.pnc.contractmanagement.master.repository;

import com.solverminds.nova.pnc.contractmanagement.master.entity.RateRequestHeader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RateRequestHeaderRepository extends JpaRepository<RateRequestHeader, String> {
}


