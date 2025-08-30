package com.ProBid.repository;

import com.ProBid.model.Bid;
import com.ProBid.model.User;
import com.ProBid.model.Auction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BidRepository extends JpaRepository<Bid, Long> {

    // ===== LEADERBOARD QUERIES =====

    /**
     * Get all bids for an auction ordered by amount (highest first) - for leaderboard
     */
    List<Bid> findByAuctionIdOrderByAmountDesc(Long auctionId);

    /**
     * Get top N bidders for an auction - for leaderboard display
     */
    @Query("SELECT b FROM Bid b WHERE b.auction.id = :auctionId " +
            "ORDER BY b.amount DESC")
    List<Bid> findTopBidsByAuctionId(@Param("auctionId") Long auctionId);

    /**
     * Get leaderboard with unique bidders (highest bid per user)
     */
    @Query("SELECT b FROM Bid b WHERE b.auction.id = :auctionId " +
            "AND b.amount = (SELECT MAX(b2.amount) FROM Bid b2 " +
            "WHERE b2.auction.id = :auctionId AND b2.bidder.id = b.bidder.id) " +
            "ORDER BY b.amount DESC")
    List<Bid> findLeaderboardByAuctionId(@Param("auctionId") Long auctionId);

    // ===== BID VALIDATION QUERIES =====

    /**
     * Get the highest bid for an auction
     */
    Optional<Bid> findTopByAuctionIdOrderByAmountDesc(Long auctionId);

    /**
     * Check if user has already bid on this auction
     */
    boolean existsByAuctionIdAndBidderId(Long auctionId, Long bidderId);

    /**
     * Get user's highest bid for a specific auction
     */
    Optional<Bid> findTopByAuctionIdAndBidderIdOrderByAmountDesc(Long auctionId, Long bidderId);

    // ===== USER ACTIVITY QUERIES =====

    /**
     * Get all bids by a user (most recent first)
     */
    List<Bid> findByBidderIdOrderByBidTimeDesc(Long bidderId);

    /**
     * Get user's bid history for a specific auction
     */
    List<Bid> findByAuctionIdAndBidderIdOrderByBidTimeDesc(Long auctionId, Long bidderId);

    // ===== STATISTICS QUERIES =====

    /**
     * Count total bids for an auction
     */
    long countByAuctionId(Long auctionId);

    /**
     * Count unique bidders for an auction
     */
    @Query("SELECT COUNT(DISTINCT b.bidder.id) FROM Bid b WHERE b.auction.id = :auctionId")
    long countDistinctBiddersByAuctionId(@Param("auctionId") Long auctionId);

    /**
     * Get recent bids for real-time updates (last 10 bids)
     */
    List<Bid> findTop10ByAuctionIdOrderByBidTimeDesc(Long auctionId);
}