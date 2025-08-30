package com.ProBid.service;

import com.ProBid.DTO.response.AuctionResponse;
import com.ProBid.model.Auction;
import com.ProBid.model.User;
import com.ProBid.repository.AuctionRepository;
import com.ProBid.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuctionService {

    private final AuctionRepository auctionRepository;
    private final UserRepository userRepository;

    public AuctionService(AuctionRepository auctionRepository, UserRepository userRepository) {
        this.auctionRepository = auctionRepository;
        this.userRepository = userRepository;
    }

    public Auction createAuction(Auction auction, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        auction.setCreatedBy(user);
        return auctionRepository.save(auction);
    }

    public AuctionResponse getAuctionById(Long id) {
        Auction auction = auctionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Auction not found"));

        return new AuctionResponse(
                auction.getId(),
                auction.getTitle(),
                auction.getDescription(),
                auction.getStartPrice(),
                auction.getCurrentPrice(),
                auction.getStartTime(),
                auction.getEndTime(),
                auction.getCreatedBy().getUsername() // just username
        );
    }

    public List<AuctionResponse> getAllAuctions() {
        return auctionRepository.findAll()
                .stream()
                .map(a -> new AuctionResponse(
                        a.getId(),
                        a.getTitle(),
                        a.getDescription(),
                        a.getStartPrice(),
                        a.getCurrentPrice(),
                        a.getStartTime(),
                        a.getEndTime(),
                        a.getCreatedBy().getUsername()
                ))
                .toList();
    }

}
