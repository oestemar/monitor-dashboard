package com.portfolio.monitordashboard.repository;

import com.portfolio.monitordashboard.entity.MonitorResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MonitorResultRepository
        extends  JpaRepository<MonitorResult, Long> {
    Optional<MonitorResult> findById(Long id);
}


