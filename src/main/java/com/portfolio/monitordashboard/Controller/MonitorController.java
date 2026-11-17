package com.portfolio.MonitorDashboard.Controller;

import com.portfolio.MonitorDashboard.entity.MonitorResult;
import com.portfolio.MonitorDashboard.repository.MonitorSiteRepository;
import com.portfolio.MonitorDashboard.repository.MonitorResultRepository;
import com.portfolio.MonitorDashboard.entity.MonitorSite;
import com.portfolio.MonitorDashboard.entity.MonitorResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.PathVariable;
import java.sql.Time;
import java.time.*;
import java.util.Optional;
import java.util.List;
import java.util.Map;
import java.util.HashMap;


@Controller
public class MonitorController {
    private final MonitorSiteRepository monitorSiteRepository;
    private final MonitorResultRepository monitorResultRepository;

    public MonitorController(
            MonitorSiteRepository monitorSiteRepository,
            MonitorResultRepository monitorResultRepository
    ){
        this.monitorSiteRepository = monitorSitetRepository;
        this.monitorResultRepository = monitorResultRepository;
    }

    @GetMapping("/")
    public String index(
            Model model
    ){
        List<MonitorResult> records;

        records =
                MonitorResultRepository.findAll(
                        Sort.by("checkTime").descending()
                );

        model.addAttribute(
                "records",
                records
        );

        return "index";
    }

    @GetMapping("/urllist")
    public String urlList(
            Model model
    ){
        List<MonitorSite> records;

        records =
                MonitorSiteRepository.findAll(
                        Sort.by("id").ascending()
                );

        model.addAttribute(
                "records",
                records
        );

        return "/urllist";
    }

    @GetMapping("/register")
    public String Register(){
        return "/register";
    }

    @PostMapping("/register")
    public String Register(
            RedirectAttributes redirectAttributes,

            @RequestParam Integer id,
            @RequestParam String siteName,
            @RequestParam String url,
            @RequestParam String keyword,
            @RequestParam Boolean active,
            @RequestParam LocalDateTime createdAt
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

        register.setCreatedAt(
                createdAt
        );

        redirectAttributes.addFlashAttribute(
                "message",
                "URLを保存しました"
        );

        monitorSitRepository.save(register);

        return "redirect:/register";
    }

    @GetMapping("/edit")
    public String edit(
            @RequestParam Long id,
            Model model
    ) {
        Optional<MonitorSite> optionalRecord =
                MonitorSiteRepository.findById(id)
                        .orElse(new MonitorSite());

        if (optionalRecord.isPresent()) {
            MonitorSite record = optionalRecord.get();

            model.addAttribute(
                    "record",
                    record
            );
        }
        return "redirect:/edit";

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
                MonitorSiteRepository.findById(id);

        if(optionalRecord.isPresent()) {
            MonitorSite record = optionalRecord.get();

            record.setSiteName(siteName);
            record.setUrl(url);
            record.setKeyword(keyword);
            record.setActive(active);
            record.setCreatedAt(createdAt);

            MonitorSiteRepository.save(record);
            redirectAttributes.addFlashAttribute(
                    "message",
                    "修正しました"
            );
        }
        return "redirect:/display";
    }

    @PostMapping("/delete/{id}")
    public String delete(
            @PathVariable Long id){

        MonitorSiteRepository.deleteById(id);

        return "redirect:/urllist";
    }
}
