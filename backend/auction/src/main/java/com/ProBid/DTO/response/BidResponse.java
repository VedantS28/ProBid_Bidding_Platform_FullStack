package com.ProBid.DTO.response;

import java.sql.Timestamp;

/**
 * Response DTO for bid information
 */
public class BidResponse {
    
    private Long id;
    private Float amount;
    private Timestamp bidTime;
    
    // Bidder information
    private Long bidderId;
    private String bidderUsername;
    
    // Auction information
    private Long auctionId;
    private String auctionTitle;
    
    // Additional metadata
    private boolean isHighestBid;
    private Integer rank; // Position in leaderboard
    
    // Constructors
    public BidResponse() {}
    
    public BidResponse(Long id, Float amount, Timestamp bidTime, 
                      Long bidderId, String bidderUsername,
                      Long auctionId, String auctionTitle) {
        this.id = id;
        this.amount = amount;
        this.bidTime = bidTime;
        this.bidderId = bidderId;
        this.bidderUsername = bidderUsername;
        this.auctionId = auctionId;
        this.auctionTitle = auctionTitle;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Float getAmount() {
        return amount;
    }
    
    public void setAmount(Float amount) {
        this.amount = amount;
    }
    
    public Timestamp getBidTime() {
        return bidTime;
    }
    
    public void setBidTime(Timestamp bidTime) {
        this.bidTime = bidTime;
    }
    
    public Long getBidderId() {
        return bidderId;
    }
    
    public void setBidderId(Long bidderId) {
        this.bidderId = bidderId;
    }
    
    public String getBidderUsername() {
        return bidderUsername;
    }
    
    public void setBidderUsername(String bidderUsername) {
        this.bidderUsername = bidderUsername;
    }
    
    public Long getAuctionId() {
        return auctionId;
    }
    
    public void setAuctionId(Long auctionId) {
        this.auctionId = auctionId;
    }
    
    public String getAuctionTitle() {
        return auctionTitle;
    }
    
    public void setAuctionTitle(String auctionTitle) {
        this.auctionTitle = auctionTitle;
    }
    
    public boolean isHighestBid() {
        return isHighestBid;
    }
    
    public void setHighestBid(boolean highestBid) {
        isHighestBid = highestBid;
    }
    
    public Integer getRank() {
        return rank;
    }
    
    public void setRank(Integer rank) {
        this.rank = rank;
    }
    
    @Override
    public String toString() {
        return "BidResponse{" +
                "id=" + id +
                ", amount=" + amount +
                ", bidTime=" + bidTime +
                ", bidderUsername='" + bidderUsername + '\'' +
                ", auctionTitle='" + auctionTitle + '\'' +
                ", isHighestBid=" + isHighestBid +
                ", rank=" + rank +
                '}';
    }
}
