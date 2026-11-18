
package com.portfolio.monitordashboard.controller;

import com.portfolio.monitordashboard.repository.MonitorSiteRepository;
import com.portfolio.monitordashboard.entity.MonitorSite;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.*;
import java.util.Optional;
import java.util.List;


@Controller
public class MonitorSiteController {
    private final MonitorSiteRepository monitorSiteRepository;

    public MonitorSiteController(
            MonitorSiteRepository monitorSiteRepository
    ){
        this.monitorSiteRepository = monitorSiteRepository;
    }

    @GetMapping("/urllist")
    public String urlList(
            Model model
    ){
        List<MonitorSite> records;

        records =
                monitorSiteRepository.findAll(
                        Sort.by("id").ascending()
                );

        model.addAttribute(
                "records",
                records
        );

        return "urllist";
    }

    @GetMapping("/register")
    public String register(){
        return "register";
    }

    @PostMapping("/register")
    public String register(
            RedirectAttributes redirectAttributes,

            @RequestParam String siteName,
            @RequestParam String url,
            @RequestParam String keyword,
            @RequestParam Boolean active
    ){
        MonitorSite register = new MonitorSite();

        register.setSiteName(
                siteName
        );

        register.setUrl(
                url
        );

        register.setKeyword(
                keyword
        );

        register.setActive(
                active
        );

        redirectAttributes.addFlashAttribute(
                "message",
                "URLを保存しました"
        );

        monitorSiteRepository.save(register);

        return "redirect:/register";
    }

    @GetMapping("/edit")
    public String edit(
            @RequestParam Integer id,
            Model model
    ) {
        Optional<MonitorSite> optionalRecord =
                monitorSiteRepository.findById(id);

        if (optionalRecord.isPresent()) {
            MonitorSite record = optionalRecord.get();

            model.addAttribute(
                    "record",
                    record
            );
        }
        return "edit";

    }

    @PostMapping("/edit")
    public String edit(
            RedirectAttributes redirectAttributes,

            @RequestParam Integer id,
            @RequestParam String siteName,
            @RequestParam String url,
            @RequestParam String keyword,
            @RequestParam Boolean active,
            @RequestParam LocalDateTime createdAt,
            Model model
    ){
        Optional<MonitorSite> optionalRecord =
                monitorSiteRepository.findById(id);

        if(optionalRecord.isPresent()) {
            MonitorSite record = optionalRecord.get();

            record.setSiteName(siteName);
            record.setUrl(url);
            record.setKeyword(keyword);
            record.setActive(active);

            monitorSiteRepository.save(record);
            redirectAttributes.addFlashAttribute(
                    "message",
                    "修正しました"
            );
        }
        return "redirect:/urllist";
    }

    @PostMapping("/delete/{id}")
    public String delete(
            @PathVariable Integer id){

        monitorSiteRepository.deleteById(id);

        return "redirect:/urllist";
    }
}


