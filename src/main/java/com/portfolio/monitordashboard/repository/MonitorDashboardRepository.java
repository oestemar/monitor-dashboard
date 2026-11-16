package com.portfolio.monitordashboard.repository;

import com.portfolio.monitordashboard.entity.MonitorDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;
import java.util.List;

public interface MonitorDashboardRepository
        extends JpaRepository<MonitorDashboard, Long>{

    Optional<MonitorDashboard> findByWorkDate(LocalDate workDate);
    Optional<MonitorDashboard> findTopByOrderByIdDesc();
    List<MonitorDashboard> findByWorkDateBetweenOrderByWorkDateDesc(
            LocalDate startDate,
            LocalDate endDate
    );
    @Query(value = """
        SELECT DISTINCT EXTRACT(YEAR FROM work_date)
        FROM time_card
        ORDER BY 1 DESC
        """, nativeQuery = true)
    List<Integer> findDistinctYears();

}

