package com.ProBid.DTO.request;

import java.sql.Timestamp;

/**
 * Request DTO for creating a new auction
 */
public class CreateAuctionRequest {
    
    private String title;
    private String description;
    private Float startPrice;
    private Timestamp startTime;
    private Timestamp endTime;
    private Long createdBy;
    
    // Constructors
    public CreateAuctionRequest() {}
    
    public CreateAuctionRequest(String title, String description, Float startPrice, 
                               Timestamp startTime, Timestamp endTime, Long createdBy) {
        this.title = title;
        this.description = description;
        this.startPrice = startPrice;
        this.startTime = startTime;
        this.endTime = endTime;
        this.createdBy = createdBy;
    }
    
    // Getters and Setters
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Float getStartPrice() {
        return startPrice;
    }
    
    public void setStartPrice(Float startPrice) {
        this.startPrice = startPrice;
    }
    
    public Timestamp getStartTime() {
        return startTime;
    }
    
    public void setStartTime(Timestamp startTime) {
        this.startTime = startTime;
    }
    
    public Timestamp getEndTime() {
        return endTime;
    }
    
    public void setEndTime(Timestamp endTime) {
        this.endTime = endTime;
    }
    
    public Long getCreatedBy() {
        return createdBy;
    }
    
    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }
    
    @Override
    public String toString() {
        return "CreateAuctionRequest{" +
                "title='" + title + '\'' +
                ", startPrice=" + startPrice +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                '}';
    }
}
