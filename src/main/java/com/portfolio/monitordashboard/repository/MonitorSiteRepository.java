package com.portfolio.monitordashboard.repository;

import com.portfolio.monitordashboard.entity.MonitorSite;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonitorSiteRepository
        extends JpaRepository<MonitorSite, Integer>{
}

