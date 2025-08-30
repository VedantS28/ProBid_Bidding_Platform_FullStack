package com.ProBid.controller;

import com.ProBid.DTO.request.CreateAuctionRequest;
import com.ProBid.DTO.response.AuctionResponse;
import com.ProBid.DTO.response.ApiResponse;
import com.ProBid.model.Auction;
import com.ProBid.service.AuctionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auctions")
@CrossOrigin(origins = "*")
public class AuctionController {

    private final AuctionService auctionService;

    public AuctionController(AuctionService auctionService) {
        this.auctionService = auctionService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AuctionResponse>> createAuction(
            @RequestBody CreateAuctionRequest request) {
        try {
            // Convert request to entity
            Auction auction = new Auction();
            auction.setTitle(request.getTitle());
            auction.setDescription(request.getDescription());
            auction.setStartPrice(request.getStartPrice());
            auction.setCurrentPrice(request.getStartPrice());
            auction.setStartTime(request.getStartTime());
            auction.setEndTime(request.getEndTime());
            
            Auction created = auctionService.createAuction(auction, request.getCreatedBy());
            AuctionResponse response = auctionService.getAuctionById(created.getId());
            
            return ResponseEntity.ok(ApiResponse.success("Auction created successfully", response));
        } catch (Exception e) {
            return ResponseEntity.status(400)
                    .body(ApiResponse.error("Failed to create auction", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AuctionResponse>> getAuction(@PathVariable Long id) {
        try {
            AuctionResponse auction = auctionService.getAuctionById(id);
            return ResponseEntity.ok(ApiResponse.success("Auction retrieved successfully", auction));
        } catch (Exception e) {
            return ResponseEntity.status(404)
                    .body(ApiResponse.error("Auction not found", e.getMessage()));
        }
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<AuctionResponse>>> getAllAuctions() {
        try {
            List<AuctionResponse> auctions = auctionService.getAllAuctions();
            return ResponseEntity.ok(ApiResponse.success("Auctions retrieved successfully", auctions));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ApiResponse.error("Failed to retrieve auctions", e.getMessage()));
        }
    }

}
