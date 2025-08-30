package com.ProBid.DTO.response;

import java.util.List;
import java.sql.Timestamp;

/**
 * Response DTO for auction leaderboard information
 */
public class LeaderboardResponse {
    
    // Auction information
    private Long auctionId;
    private String auctionTitle;
    private String auctionDescription;
    private Timestamp auctionEndTime;
    
    // Bidding statistics
    private Float currentHighestBid;
    private Float startingPrice;
    private Integer totalBids;
    private Integer uniqueBidders;
    
    // Leaderboard data
    private List<BidResponse> topBids;
    private BidResponse userHighestBid; // Current user's highest bid
    
    // Real-time metadata
    private Timestamp lastUpdated;
    private boolean auctionActive;
    
    // Constructors
    public LeaderboardResponse() {}
    
    public LeaderboardResponse(Long auctionId, String auctionTitle) {
        this.auctionId = auctionId;
        this.auctionTitle = auctionTitle;
        this.lastUpdated = new Timestamp(System.currentTimeMillis());
    }
    
    // Getters and Setters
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
    
    public String getAuctionDescription() {
        return auctionDescription;
    }
    
    public void setAuctionDescription(String auctionDescription) {
        this.auctionDescription = auctionDescription;
    }
    
    public Timestamp getAuctionEndTime() {
        return auctionEndTime;
    }
    
    public void setAuctionEndTime(Timestamp auctionEndTime) {
        this.auctionEndTime = auctionEndTime;
    }
    
    public Float getCurrentHighestBid() {
        return currentHighestBid;
    }
    
    public void setCurrentHighestBid(Float currentHighestBid) {
        this.currentHighestBid = currentHighestBid;
    }
    
    public Float getStartingPrice() {
        return startingPrice;
    }
    
    public void setStartingPrice(Float startingPrice) {
        this.startingPrice = startingPrice;
    }
    
    public Integer getTotalBids() {
        return totalBids;
    }
    
    public void setTotalBids(Integer totalBids) {
        this.totalBids = totalBids;
    }
    
    public Integer getUniqueBidders() {
        return uniqueBidders;
    }
    
    public void setUniqueBidders(Integer uniqueBidders) {
        this.uniqueBidders = uniqueBidders;
    }
    
    public List<BidResponse> getTopBids() {
        return topBids;
    }
    
    public void setTopBids(List<BidResponse> topBids) {
        this.topBids = topBids;
    }
    
    public BidResponse getUserHighestBid() {
        return userHighestBid;
    }
    
    public void setUserHighestBid(BidResponse userHighestBid) {
        this.userHighestBid = userHighestBid;
    }
    
    public Timestamp getLastUpdated() {
        return lastUpdated;
    }
    
    public void setLastUpdated(Timestamp lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
    
    public boolean isAuctionActive() {
        return auctionActive;
    }
    
    public void setAuctionActive(boolean auctionActive) {
        this.auctionActive = auctionActive;
    }
    
    @Override
    public String toString() {
        return "LeaderboardResponse{" +
                "auctionId=" + auctionId +
                ", auctionTitle='" + auctionTitle + '\'' +
                ", currentHighestBid=" + currentHighestBid +
                ", totalBids=" + totalBids +
                ", uniqueBidders=" + uniqueBidders +
                ", auctionActive=" + auctionActive +
                '}';
    }
}
