package com.ProBid.DTO.request;

/**
 * Request DTO for placing a new bid
 */
public class PlaceBidRequest {
    
    private Long auctionId;
    private Float amount;
    private Long bidderId;
    
    // Constructors
    public PlaceBidRequest() {}
    
    public PlaceBidRequest(Long auctionId, Float amount, Long bidderId) {
        this.auctionId = auctionId;
        this.amount = amount;
        this.bidderId = bidderId;
    }
    
    // Getters and Setters
    public Long getAuctionId() {
        return auctionId;
    }
    
    public void setAuctionId(Long auctionId) {
        this.auctionId = auctionId;
    }
    
    public Float getAmount() {
        return amount;
    }
    
    public void setAmount(Float amount) {
        this.amount = amount;
    }
    
    public Long getBidderId() {
        return bidderId;
    }
    
    public void setBidderId(Long bidderId) {
        this.bidderId = bidderId;
    }
    
    @Override
    public String toString() {
        return "PlaceBidRequest{" +
                "auctionId=" + auctionId +
                ", amount=" + amount +
                ", bidderId=" + bidderId +
                '}';
    }
}
