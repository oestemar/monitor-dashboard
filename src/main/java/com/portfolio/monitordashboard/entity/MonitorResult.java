package com.portfolio.monitordashboard.entity;

import com.portfolio.monitordashboard.enums.MonitorStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class MonitorResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDateTime checkTime;
    private String siteName;
    @Column(length = 500)
    private String url;
    @Enumerated(EnumType.STRING)
    private MonitorStatus status;
    private Integer statusCode;
    private Boolean keywordFound;
    private Integer responseTime;
    private String actualTitle;
    private Boolean titleMatch;
    private String errorMessage;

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

    public MonitorStatus getStatus() {
        return status;
    }

    public void setStatus(MonitorStatus status){
        this.status = status;
    }

    public Integer getStatusCode(){
        return statusCode;
    }

    public void setStatusCode(Integer statusCode){
        this.statusCode = statusCode;
    }

    public Boolean getKeywordFound(){
        return keywordFound;
    }

    public void setKeywordFound(Boolean keywordFound){
        this.keywordFound = keywordFound;
    }

    public Integer getResponseTime(){
        return responseTime;
    }

    public void setResponseTime(Integer responseTime){
        this.responseTime = responseTime;
    }

    public String getActualTitle(){
        return actualTitle;
    }

    public void setActualTitle(String actualTitle){
        this.actualTitle = actualTitle;
    }

    public Boolean getTitleMatch(){
        return titleMatch;
    }

    public void setTitleMatch(Boolean titleMatch){
        this.titleMatch = titleMatch;
    }

    public String getErrorMessage(){
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage){
        this.errorMessage = errorMessage;
    }

}
