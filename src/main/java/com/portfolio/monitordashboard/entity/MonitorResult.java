package com.portfolio.monitordashboard.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class MonitorResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDateTime checkTime;
    private String siteName;
    private String url;
    private String status;
    private Boolean statusCode;
    private Boolean keywordFound;

    public MonitorResult(){

    }

    public Integer getId(){
        return id;
    }

    public void setId(Integer id){
        this.id = id;
    }

    public LocalDateTime getCheckTime(){
        return checkTime;
    }

    public void setCheckTime(LocalDateTime checkTime){
        this.checkTime = checkTime;
    }

    public String getSiteName(){
        return siteName;
    }

    public void setSiteName(String siteName){
        this.siteName = siteName;
    }

    public String getUrl(){
        return url;
    }

    public void setUrl(String url){
        this.url = url;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public Boolean getStatusCode(){
        return statusCode;
    }

    public void setStatusCode(Boolean statusCode){
        this.statusCode = statusCode;
    }

    public Boolean getKeywordFound(){
        return keywordFound;
    }

    public void setKeywordFound(Boolean keywordFound){
        this.keywordFound = keywordFound;
    }

}
