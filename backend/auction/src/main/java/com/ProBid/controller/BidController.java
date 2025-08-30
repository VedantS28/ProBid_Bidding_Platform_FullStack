package com.ProBid.controller;

import com.ProBid.DTO.request.LeaderboardRequest;
import com.ProBid.DTO.request.PlaceBidRequest;
import com.ProBid.DTO.response.ApiResponse;
import com.ProBid.DTO.response.BidResponse;
import com.ProBid.DTO.response.LeaderboardResponse;
import com.ProBid.service.BidService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for bid operations and leaderboard functionality
 */
@RestController
@RequestMapping("/api/bids")
@CrossOrigin(origins = "*") // Configure appropriately for production
public class BidController {
    
    @Autowired
    private BidService bidService;
    
    // ===== BID OPERATIONS =====
    
    /**
     * Place a new bid on an auction
     */
    @PostMapping("/place")
    public ResponseEntity<ApiResponse<BidResponse>> placeBid(@RequestBody PlaceBidRequest request) {
        try {
            BidResponse bidResponse = bidService.placeBid(request);
            return ResponseEntity.ok(ApiResponse.success("Bid placed successfully", bidResponse));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Failed to place bid", e.getMessage()));
        }
    }
    
    /**
     * Get all bids for a specific auction
     */
    @GetMapping("/auction/{auctionId}")
    public ResponseEntity<ApiResponse<List<BidResponse>>> getBidsForAuction(@PathVariable Long auctionId) {
        try {
            List<BidResponse> bids = bidService.getBidsForAuction(auctionId);
            return ResponseEntity.ok(ApiResponse.success("Bids retrieved successfully", bids));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve bids", e.getMessage()));
        }
    }
    
    /**
     * Get user's bid history for an auction
     */
    @GetMapping("/auction/{auctionId}/user/{userId}")
    public ResponseEntity<ApiResponse<List<BidResponse>>> getUserBidsForAuction(
            @PathVariable Long auctionId, 
            @PathVariable Long userId) {
        try {
            List<BidResponse> bids = bidService.getUserBidsForAuction(auctionId, userId);
            return ResponseEntity.ok(ApiResponse.success("User bids retrieved successfully", bids));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve user bids", e.getMessage()));
        }
    }
    
    // ===== LEADERBOARD OPERATIONS =====
    
    /**
     * Get leaderboard for an auction
     */
    @GetMapping("/leaderboard/{auctionId}")
    public ResponseEntity<ApiResponse<LeaderboardResponse>> getLeaderboard(
            @PathVariable Long auctionId,
            @RequestParam(defaultValue = "10") Integer limit,
            @RequestParam(defaultValue = "amount") String sortBy,
            @RequestParam(defaultValue = "desc") String sortOrder) {
        try {
            LeaderboardRequest request = new LeaderboardRequest(auctionId, limit, sortBy, sortOrder);
            LeaderboardResponse leaderboard = bidService.getLeaderboard(request);
            return ResponseEntity.ok(ApiResponse.success("Leaderboard retrieved successfully", leaderboard));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve leaderboard", e.getMessage()));
        }
    }
    
    /**
     * Get leaderboard with user-specific information
     */
    @GetMapping("/leaderboard/{auctionId}/user/{userId}")
    public ResponseEntity<ApiResponse<LeaderboardResponse>> getLeaderboardForUser(
            @PathVariable Long auctionId,
            @PathVariable Long userId,
            @RequestParam(defaultValue = "10") Integer limit,
            @RequestParam(defaultValue = "amount") String sortBy,
            @RequestParam(defaultValue = "desc") String sortOrder) {
        try {
            LeaderboardRequest request = new LeaderboardRequest(auctionId, limit, sortBy, sortOrder);
            LeaderboardResponse leaderboard = bidService.getLeaderboardForUser(request, userId);
            return ResponseEntity.ok(ApiResponse.success("User leaderboard retrieved successfully", leaderboard));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve user leaderboard", e.getMessage()));
        }
    }
    
    /**
     * Get recent bids for real-time updates
     */
    @GetMapping("/recent/{auctionId}")
    public ResponseEntity<ApiResponse<List<BidResponse>>> getRecentBids(
            @PathVariable Long auctionId,
            @RequestParam(defaultValue = "10") Integer limit) {
        try {
            List<BidResponse> recentBids = bidService.getRecentBids(auctionId, limit);
            return ResponseEntity.ok(ApiResponse.success("Recent bids retrieved successfully", recentBids));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve recent bids", e.getMessage()));
        }
    }
    
    /**
     * Get bid statistics for an auction
     */
    @GetMapping("/stats/{auctionId}")
    public ResponseEntity<ApiResponse<LeaderboardResponse>> getBidStatistics(@PathVariable Long auctionId) {
        try {
            LeaderboardResponse stats = bidService.getBidStatistics(auctionId);
            return ResponseEntity.ok(ApiResponse.success("Bid statistics retrieved successfully", stats));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve bid statistics", e.getMessage()));
        }
    }
}
