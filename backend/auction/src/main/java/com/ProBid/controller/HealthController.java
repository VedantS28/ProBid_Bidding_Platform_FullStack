package com.ProBid.controller;

import com.ProBid.DTO.response.ApiResponse;
import com.ProBid.repository.AuctionRepository;
import com.ProBid.repository.BidRepository;
import com.ProBid.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;

/**
 * Health Check Controller to verify service status
 */
@RestController
@RequestMapping("/api/health")
@CrossOrigin(origins = "*")
public class HealthController {
    
    @Autowired
    private AuctionRepository auctionRepository;
    
    @Autowired
    private BidRepository bidRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    /**
     * Basic health check endpoint
     */
    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> healthCheck() {
        Map<String, Object> healthData = new HashMap<>();
        healthData.put("status", "UP");
        healthData.put("timestamp", new Timestamp(System.currentTimeMillis()));
        healthData.put("service", "ProBid Auction Service");
        healthData.put("version", "1.0.0");
        
        return ResponseEntity.ok(ApiResponse.success("Service is healthy", healthData));
    }
    
    /**
     * Detailed health check with database connectivity
     */
    @GetMapping("/detailed")
    public ResponseEntity<ApiResponse<Map<String, Object>>> detailedHealthCheck() {
        Map<String, Object> healthData = new HashMap<>();
        boolean isHealthy = true;
        
        try {
            // Check database connectivity by counting records
            long userCount = userRepository.count();
            long auctionCount = auctionRepository.count();
            long bidCount = bidRepository.count();
            
            healthData.put("database", "UP");
            healthData.put("users", userCount);
            healthData.put("auctions", auctionCount);
            healthData.put("bids", bidCount);
            
        } catch (Exception e) {
            isHealthy = false;
            healthData.put("database", "DOWN");
            healthData.put("error", e.getMessage());
        }
        
        healthData.put("status", isHealthy ? "UP" : "DOWN");
        healthData.put("timestamp", new Timestamp(System.currentTimeMillis()));
        healthData.put("service", "ProBid Auction Service");
        healthData.put("version", "1.0.0");
        
        if (isHealthy) {
            return ResponseEntity.ok(ApiResponse.success("Service is healthy", healthData));
        } else {
            ApiResponse<Map<String, Object>> response = new ApiResponse<>();
            response.setSuccess(false);
            response.setMessage("Service is unhealthy");
            response.setData(healthData);
            return ResponseEntity.status(503).body(response);
        }
    }
    
    /**
     * Simple ping endpoint
     */
    @GetMapping("/ping")
    public ResponseEntity<ApiResponse<String>> ping() {
        return ResponseEntity.ok(ApiResponse.success("pong"));
    }
}
