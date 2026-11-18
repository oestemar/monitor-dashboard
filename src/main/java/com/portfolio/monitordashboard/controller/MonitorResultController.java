package com.portfolio.monitordashboard.controller;

import com.portfolio.monitordashboard.entity.MonitorResult;
import com.portfolio.monitordashboard.repository.MonitorResultRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.data.domain.Sort;

import java.util.List;


@Controller
public class MonitorResultController {
    private final MonitorResultRepository monitorResultRepository;

    public MonitorResultController(
            MonitorResultRepository monitorResultRepository
    ) {
        this.monitorResultRepository = monitorResultRepository;
    }

    @GetMapping("/")
    public String index(
            Model model
    ) {
        List<MonitorResult> records;

        records =
                monitorResultRepository.findAll(
                        Sort.by("checkTime").descending()
                );

        model.addAttribute(
                "records",
                records
        );

        return "index";
    }

}