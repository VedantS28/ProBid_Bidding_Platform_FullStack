package com.ProBid.testdata;

import com.ProBid.model.Auction;
import com.ProBid.model.User;
import com.ProBid.repository.AuctionRepository;
import com.ProBid.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
@ComponentScan(basePackages = "com.ProBid")
@EntityScan(basePackages = "com.ProBid.model")
@EnableJpaRepositories(basePackages = "com.ProBid.repository")
public class DataLoaderApplication implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuctionRepository auctionRepository;

    public static void main(String[] args) {
        // Set timezone to UTC to avoid PostgreSQL timezone issues
        System.setProperty("user.timezone", "UTC");
        System.setProperty("spring.main.web-application-type", "none");
        SpringApplication.run(DataLoaderApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting data loading process...");
        
        // Clear existing data first
        if (args.length > 0 && "--clear".equals(args[0])) {
            System.out.println("Clearing existing data...");
            auctionRepository.deleteAll();
            userRepository.deleteAll();
        }
        
        try {
            loadUsers();
            loadAuctions();
            System.out.println("Demo data loaded successfully!");
        } catch (Exception e) {
            System.err.println("Error loading demo data: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("Data loading completed. Application will exit.");
    }

    private void loadUsers() throws Exception {
        System.out.println("Loading users...");
        
        // Check if users already exist
        if (userRepository.count() > 0) {
            System.out.println("Users already exist in database. Skipping user data loading.");
            return;
        }
        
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
                    user.setPassword(data[2].trim());
                    users.add(user);
                }
            }
        }
        
        userRepository.saveAll(users);
        System.out.println("Loaded " + users.size() + " users");
    }

    private void loadAuctions() throws Exception {
        System.out.println("Loading auctions...");
        
        // Check if auctions already exist
        if (auctionRepository.count() > 0) {
            System.out.println("Auctions already exist in database. Skipping auction data loading.");
            return;
        }
        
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
