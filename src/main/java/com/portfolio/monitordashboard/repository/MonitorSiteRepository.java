package com.portfolio.MonitorSite.repository;

import com.portfolio.MonitorSite.entity.MonitorSite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

public interface MonitorSiteRepository
        extends JpaRepository<MonitorSite, Long>{

    Optional<> findByWorkDate(LocalDate workDate);
    Optional<MonitorSite> findTopByOrderByIdDesc();
    List<MonitorSite> findByWorkDateBetweenOrderByWorkDateDesc(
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

