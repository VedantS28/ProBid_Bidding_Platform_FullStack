package com.ProBid.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Table(name = "bids")
@Setter
@Getter
@NoArgsConstructor
public class Bid {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Float amount;

    @Column(name = "bid_time", nullable = false)
    private Timestamp bidTime;

    // Many bids can belong to one auction
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auction_id", nullable = false)
    private Auction auction;

    // Many bids can be placed by one user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User bidder;

    public Bid(Float amount, Auction auction, User bidder) {
        this.amount = amount;
        this.auction = auction;
        this.bidder = bidder;
        this.bidTime = new Timestamp(System.currentTimeMillis());
    }

    @Override
    public String toString() {
        return "Bid{" +
                "id=" + id +
                ", amount=" + amount +
                ", bidTime=" + bidTime +
                ", auctionId=" + (auction != null ? auction.getId() : null) +
                ", bidderId=" + (bidder != null ? bidder.getId() : null) +
                '}';
    }
}