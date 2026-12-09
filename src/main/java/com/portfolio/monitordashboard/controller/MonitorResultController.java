package com.portfolio.monitordashboard.controller;

import com.portfolio.monitordashboard.entity.MonitorResult;
import com.portfolio.monitordashboard.enums.MonitorStatus;
import com.portfolio.monitordashboard.repository.MonitorResultRepository;
import com.portfolio.monitordashboard.entity.MonitorSite;
import com.portfolio.monitordashboard.repository.MonitorSiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.ArrayList;


@Controller
public class MonitorResultController {
    private final MonitorResultRepository monitorResultRepository;
    private final MonitorSiteRepository monitorSiteRepository;

    public MonitorResultController(
            MonitorResultRepository monitorResultRepository,
            MonitorSiteRepository monitorSiteRepository
    ) {
        this.monitorResultRepository = monitorResultRepository;
        this.monitorSiteRepository = monitorSiteRepository;
    }

    @GetMapping("/")
    public String index(
            Model model
    ) {

        long num = monitorSiteRepository.count();
        System.out.println("nums:" + num);

        List<MonitorResult> records;
        if (num == 0) {
            records = new ArrayList<>();
        } else {
            Pageable pageable =
                    PageRequest.of(
                            0,
                            (int) num,
                            Sort.by(
                                    Sort.Order.desc("checkTime"),
                                    Sort.Order.asc("id")
                            )
                    );

            records = monitorResultRepository
                    .findAll(pageable)
                    .getContent();
        }

        long okCount = records.stream()
                        .filter(r -> r.getStatus() == MonitorStatus.OK)
                                .count();

        long ngCount = records.stream()
                        .filter(r -> r.getStatus() == MonitorStatus.NG)
                                .count();

        long timeoutCount = records.stream()
                        .filter(r -> r.getStatus() == MonitorStatus.TIMEOUT)
                                .count();

        model.addAttribute(
                "records",
                records
        );

        model.addAttribute(
                "num",
                num
        );

        model.addAttribute(
                "okCount",
                okCount
        );

        model.addAttribute(
                "ngCount",
                ngCount
        );

        model.addAttribute(
                "timeoutCount",
                timeoutCount
        );

        return "index";
    }

    @GetMapping("/display")
    public String display(
            Model model
    ) {
        List<MonitorResult> records =
                monitorResultRepository.findAll(
                        Sort.by(
                                Sort.Order.desc("checkTime"),
                                Sort.Order.asc("id")
                        )
                );

        model.addAttribute(
                "records",
                records
        );

        return "display";
    }

}