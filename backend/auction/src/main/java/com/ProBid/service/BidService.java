package com.ProBid.service;

import com.ProBid.DTO.request.LeaderboardRequest;
import com.ProBid.DTO.request.PlaceBidRequest;
import com.ProBid.DTO.response.BidResponse;
import com.ProBid.DTO.response.LeaderboardResponse;
import com.ProBid.model.Auction;
import com.ProBid.model.Bid;
import com.ProBid.model.User;
import com.ProBid.repository.AuctionRepository;
import com.ProBid.repository.BidRepository;
import com.ProBid.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Service layer for handling bid operations and leaderboard functionality
 */
@Service
@Transactional
public class BidService {
    
    @Autowired
    private BidRepository bidRepository;
    
    @Autowired
    private AuctionRepository auctionRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    // ===== BID PLACEMENT =====
    
    /**
     * Place a new bid on an auction
     */
    public BidResponse placeBid(PlaceBidRequest request) throws Exception {
        // Validate request
        validateBidRequest(request);
        
        // Get auction and user
        Auction auction = getAuctionOrThrow(request.getAuctionId());
        User bidder = getUserOrThrow(request.getBidderId());
        
        // Validate bid business rules
        validateBidBusinessRules(request, auction);
        
        // Create and save bid
        Bid bid = new Bid(request.getAmount(), auction, bidder);
        bid = bidRepository.save(bid);
        
        // Update auction current price
        updateAuctionCurrentPrice(auction, request.getAmount());
        
        // Convert to response DTO
        BidResponse response = convertToBidResponse(bid);
        response.setHighestBid(true); // New bid is always the highest
        
        return response;
    }
    
    /**
     * Get all bids for a specific auction
     */
    public List<BidResponse> getBidsForAuction(Long auctionId) {
        List<Bid> bids = bidRepository.findByAuctionIdOrderByAmountDesc(auctionId);
        return convertToBidResponses(bids);
    }
    
    /**
     * Get user's bid history for an auction
     */
    public List<BidResponse> getUserBidsForAuction(Long auctionId, Long userId) {
        List<Bid> bids = bidRepository.findByAuctionIdAndBidderIdOrderByBidTimeDesc(auctionId, userId);
        return convertToBidResponses(bids);
    }
    
    // ===== LEADERBOARD FUNCTIONALITY =====
    
    /**
     * Get leaderboard for an auction
     */
    public LeaderboardResponse getLeaderboard(LeaderboardRequest request) throws Exception {
        Auction auction = getAuctionOrThrow(request.getAuctionId());
        
        // Get leaderboard data
        List<Bid> topBids = getTopBids(request);
        List<BidResponse> topBidResponses = convertToBidResponsesWithRank(topBids);
        
        // Get statistics
        long totalBids = bidRepository.countByAuctionId(request.getAuctionId());
        long uniqueBidders = bidRepository.countDistinctBiddersByAuctionId(request.getAuctionId());
        
        // Get highest bid
        Optional<Bid> highestBid = bidRepository.findTopByAuctionIdOrderByAmountDesc(request.getAuctionId());
        
        // Build response
        LeaderboardResponse response = new LeaderboardResponse(auction.getId(), auction.getTitle());
        response.setAuctionDescription(auction.getDescription());
        response.setAuctionEndTime(auction.getEndTime());
        response.setStartingPrice(auction.getStartPrice());
        response.setCurrentHighestBid(highestBid.map(Bid::getAmount).orElse(auction.getStartPrice()));
        response.setTotalBids((int) totalBids);
        response.setUniqueBidders((int) uniqueBidders);
        response.setTopBids(topBidResponses);
        response.setAuctionActive(isAuctionActive(auction));
        response.setLastUpdated(new Timestamp(System.currentTimeMillis()));
        
        return response;
    }
    
    /**
     * Get leaderboard with user's specific bid info
     */
    public LeaderboardResponse getLeaderboardForUser(LeaderboardRequest request, Long userId) throws Exception {
        LeaderboardResponse response = getLeaderboard(request);
        
        // Get user's highest bid for this auction
        Optional<Bid> userHighestBid = bidRepository.findTopByAuctionIdAndBidderIdOrderByAmountDesc(
            request.getAuctionId(), userId);
        
        if (userHighestBid.isPresent()) {
            BidResponse userBidResponse = convertToBidResponse(userHighestBid.get());
            response.setUserHighestBid(userBidResponse);
        }
        
        return response;
    }
    
    /**
     * Get recent bids for real-time updates
     */
    public List<BidResponse> getRecentBids(Long auctionId, int limit) {
        List<Bid> recentBids = bidRepository.findTop10ByAuctionIdOrderByBidTimeDesc(auctionId);
        
        return recentBids.stream()
                .limit(limit)
                .map(this::convertToBidResponse)
                .collect(Collectors.toList());
    }
    
    // ===== VALIDATION METHODS =====
    
    private void validateBidRequest(PlaceBidRequest request) throws Exception {
        if (request.getAuctionId() == null) {
            throw new Exception("Auction ID is required");
        }
        if (request.getBidderId() == null) {
            throw new Exception("Bidder ID is required");
        }
        if (request.getAmount() == null || request.getAmount() <= 0) {
            throw new Exception("Bid amount must be positive");
        }
    }
    
    private void validateBidBusinessRules(PlaceBidRequest request, Auction auction) throws Exception {
        // Check if auction is active
        if (!isAuctionActive(auction)) {
            throw new Exception("Auction is not active");
        }
        
        // Check if bid amount is higher than current price
        if (request.getAmount() <= auction.getCurrentPrice()) {
            throw new Exception("Bid amount must be higher than current price: $" + auction.getCurrentPrice());
        }
        
        // Check if bid amount is at least starting price
        if (request.getAmount() < auction.getStartPrice()) {
            throw new Exception("Bid amount must be at least the starting price: $" + auction.getStartPrice());
        }
        
        // Optional: Check if user is not the auction creator
        if (auction.getCreatedBy().getId().equals(request.getBidderId())) {
            throw new Exception("Auction creator cannot bid on their own auction");
        }
    }
    
    private boolean isAuctionActive(Auction auction) {
        Timestamp now = new Timestamp(System.currentTimeMillis());
        return now.after(auction.getStartTime()) && now.before(auction.getEndTime());
    }
    
    // ===== HELPER METHODS =====
    
    private Auction getAuctionOrThrow(Long auctionId) throws Exception {
        return auctionRepository.findById(auctionId)
                .orElseThrow(() -> new Exception("Auction not found with ID: " + auctionId));
    }
    
    private User getUserOrThrow(Long userId) throws Exception {
        return userRepository.findById(userId)
                .orElseThrow(() -> new Exception("User not found with ID: " + userId));
    }
    
    private void updateAuctionCurrentPrice(Auction auction, Float newPrice) {
        auction.setCurrentPrice(newPrice);
        auctionRepository.save(auction);
    }
    
    private List<Bid> getTopBids(LeaderboardRequest request) {
        if ("time".equals(request.getSortBy())) {
            return bidRepository.findTop10ByAuctionIdOrderByBidTimeDesc(request.getAuctionId())
                    .stream().limit(request.getLimit()).collect(Collectors.toList());
        } else {
            // Default: sort by amount
            return bidRepository.findLeaderboardByAuctionId(request.getAuctionId())
                    .stream().limit(request.getLimit()).collect(Collectors.toList());
        }
    }
    
    // ===== CONVERSION METHODS =====
    
    private BidResponse convertToBidResponse(Bid bid) {
        BidResponse response = new BidResponse();
        response.setId(bid.getId());
        response.setAmount(bid.getAmount());
        response.setBidTime(bid.getBidTime());
        response.setBidderId(bid.getBidder().getId());
        response.setBidderUsername(bid.getBidder().getUsername());
        response.setAuctionId(bid.getAuction().getId());
        response.setAuctionTitle(bid.getAuction().getTitle());
        return response;
    }
    
    private List<BidResponse> convertToBidResponses(List<Bid> bids) {
        return bids.stream()
                .map(this::convertToBidResponse)
                .collect(Collectors.toList());
    }
    
    private List<BidResponse> convertToBidResponsesWithRank(List<Bid> bids) {
        return IntStream.range(0, bids.size())
                .mapToObj(i -> {
                    BidResponse response = convertToBidResponse(bids.get(i));
                    response.setRank(i + 1);
                    response.setHighestBid(i == 0); // First bid is highest
                    return response;
                })
                .collect(Collectors.toList());
    }
    
    // ===== STATISTICS METHODS =====
    
    /**
     * Get bid statistics for an auction
     */
    public LeaderboardResponse getBidStatistics(Long auctionId) throws Exception {
        Auction auction = getAuctionOrThrow(auctionId);
        
        long totalBids = bidRepository.countByAuctionId(auctionId);
        long uniqueBidders = bidRepository.countDistinctBiddersByAuctionId(auctionId);
        Optional<Bid> highestBid = bidRepository.findTopByAuctionIdOrderByAmountDesc(auctionId);
        
        LeaderboardResponse response = new LeaderboardResponse(auctionId, auction.getTitle());
        response.setCurrentHighestBid(highestBid.map(Bid::getAmount).orElse(auction.getStartPrice()));
        response.setStartingPrice(auction.getStartPrice());
        response.setTotalBids((int) totalBids);
        response.setUniqueBidders((int) uniqueBidders);
        response.setAuctionActive(isAuctionActive(auction));
        
        return response;
    }
}
