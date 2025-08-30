package com.ProBid.testdata;

import com.ProBid.model.Auction;
import com.ProBid.model.User;
import com.ProBid.repository.AuctionRepository;
import com.ProBid.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.core.io.ClassPathResource;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuctionRepository auctionRepository;

    @Value("${app.load-demo-data:false}")
    private boolean loadDemoData;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("DataLoader.run() called!");
        System.out.println("loadDemoData property value: " + loadDemoData);
        
        if (!loadDemoData) {
            System.out.println("Demo data loading is disabled. Set app.load-demo-data=true to enable.");
            return;
        }

        // Check if data already exists to avoid duplicates
        long userCount = userRepository.count();
        System.out.println("Current user count: " + userCount);
        
        if (userCount > 0) {
            System.out.println("Data already exists. Skipping data loading.");
            return;
        }

        System.out.println("Loading demo data...");
        
        try {
            loadUsers();
            loadAuctions();
            System.out.println("Demo data loaded successfully!");
        } catch (Exception e) {
            System.err.println("Error loading demo data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void loadUsers() throws Exception {
        System.out.println("Loading users...");
        
        ClassPathResource resource = new ClassPathResource("demo-data/users.csv");
        List<User> users = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = parseCSVLine(line);
                if (data.length == 3) {
                    User user = new User();
                    user.setUsername(data[0].trim());
                    user.setEmail(data[1].trim());
                    user.setPassword(data[2].trim()); // In production, this should be hashed
                    users.add(user);
                }
            }
        }
        
        userRepository.saveAll(users);
        System.out.println("Loaded " + users.size() + " users");
    }

    private void loadAuctions() throws Exception {
        System.out.println("Loading auctions...");
        
        ClassPathResource resource = new ClassPathResource("demo-data/auctions.csv");
        List<Auction> auctions = new ArrayList<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        
        try (BufferedReader br = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = parseCSVLine(line);
                if (data.length == 7) {
                    Auction auction = new Auction();
                    auction.setTitle(data[0].trim());
                    auction.setDescription(data[1].trim());
                    auction.setStartPrice(Float.parseFloat(data[2].trim()));
                    auction.setCurrentPrice(Float.parseFloat(data[3].trim()));
                    auction.setStartTime(new Timestamp(dateFormat.parse(data[4].trim()).getTime()));
                    auction.setEndTime(new Timestamp(dateFormat.parse(data[5].trim()).getTime()));
                    
                    // Find the user by ID
                    Long userId = Long.parseLong(data[6].trim());
                    Optional<User> user = userRepository.findById(userId);
                    if (user.isPresent()) {
                        auction.setCreatedBy(user.get());
                        auctions.add(auction);
                    } else {
                        System.err.println("Warning: User with ID " + userId + " not found for auction: " + auction.getTitle());
                    }
                }
            }
        }
        
        auctionRepository.saveAll(auctions);
        System.out.println("Loaded " + auctions.size() + " auctions");
    }

    private String[] parseCSVLine(String line) {
        List<String> result = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder current = new StringBuilder();
        
        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                result.add(current.toString());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }
        result.add(current.toString());
        
        return result.toArray(new String[0]);
    }
}
