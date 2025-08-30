package com.ProBid.DTO.response;

import java.sql.Timestamp;

/**
 * Response DTO for auction information
 */
public class AuctionResponse {
    
    private Long id;
    private String title;
    private String description;
    private Float startPrice;
    private Float currentPrice;
    private Timestamp startTime;
    private Timestamp endTime;
    private String createdByUsername;
    private boolean isActive;
    private int totalBids;
    
    // Constructors
    public AuctionResponse() {}
    
    public AuctionResponse(Long id, String title, String description, Float startPrice, 
                          Float currentPrice, Timestamp startTime, Timestamp endTime, 
                          String createdByUsername) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.startPrice = startPrice;
        this.currentPrice = currentPrice;
        this.startTime = startTime;
        this.endTime = endTime;
        this.createdByUsername = createdByUsername;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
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
    
    public Float getCurrentPrice() {
        return currentPrice;
    }
    
    public void setCurrentPrice(Float currentPrice) {
        this.currentPrice = currentPrice;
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
    
    public String getCreatedByUsername() {
        return createdByUsername;
    }
    
    public void setCreatedByUsername(String createdByUsername) {
        this.createdByUsername = createdByUsername;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    public int getTotalBids() {
        return totalBids;
    }
    
    public void setTotalBids(int totalBids) {
        this.totalBids = totalBids;
    }
    
    @Override
    public String toString() {
        return "AuctionResponse{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", currentPrice=" + currentPrice +
                ", isActive=" + isActive +
                ", totalBids=" + totalBids +
                '}';
    }
}
