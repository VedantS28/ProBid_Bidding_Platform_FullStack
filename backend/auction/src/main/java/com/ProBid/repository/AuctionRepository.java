package com.ProBid.repository;

import com.ProBid.model.Auction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuctionRepository extends JpaRepository<Auction, Long> {
    // Custom queries can go here later (e.g., findByCreatedBy, findActiveAuctions, etc.)
}
