package com.portfolio.monitordashboard.repository;

import com.portfolio.monitordashboard.enums.MonitorStatus;
import com.portfolio.monitordashboard.entity.MonitorResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface MonitorResultRepository
        extends  JpaRepository<MonitorResult, Integer> {
    List<MonitorResult> findAllByOrderByCheckTimeDesc();
    long countByStatus(MonitorStatus status);
    @Query("""
            SELECT MAX(m.checkTime)
            FROM MonitorResult m
    """)
    LocalDateTime findLatestCheckTime();
}


