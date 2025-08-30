package com.ProBid.DTO.request;

/**
 * Request DTO for getting leaderboard with filters
 */
public class LeaderboardRequest {
    
    private Long auctionId;
    private Integer limit = 10; // Default to top 10
    private String sortBy = "amount"; // amount, time
    private String sortOrder = "desc"; // desc, asc
    
    // Constructors
    public LeaderboardRequest() {}
    
    public LeaderboardRequest(Long auctionId) {
        this.auctionId = auctionId;
    }
    
    public LeaderboardRequest(Long auctionId, Integer limit, String sortBy, String sortOrder) {
        this.auctionId = auctionId;
        this.limit = limit;
        this.sortBy = sortBy;
        this.sortOrder = sortOrder;
    }
    
    // Getters and Setters
    public Long getAuctionId() {
        return auctionId;
    }
    
    public void setAuctionId(Long auctionId) {
        this.auctionId = auctionId;
    }
    
    public Integer getLimit() {
        return limit;
    }
    
    public void setLimit(Integer limit) {
        this.limit = limit != null && limit > 0 ? limit : 10;
    }
    
    public String getSortBy() {
        return sortBy;
    }
    
    public void setSortBy(String sortBy) {
        this.sortBy = sortBy != null ? sortBy : "amount";
    }
    
    public String getSortOrder() {
        return sortOrder;
    }
    
    public void setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder != null ? sortOrder : "desc";
    }
    
    @Override
    public String toString() {
        return "LeaderboardRequest{" +
                "auctionId=" + auctionId +
                ", limit=" + limit +
                ", sortBy='" + sortBy + '\'' +
                ", sortOrder='" + sortOrder + '\'' +
                '}';
    }
}
