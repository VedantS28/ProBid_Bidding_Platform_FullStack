package com.ProBid;

import com.ProBid.model.User;
import com.ProBid.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.TimeZone;

@SpringBootApplication
public class AuctionApplication {

	public static void main(String[] args) {        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
		SpringApplication.run(AuctionApplication.class, args);
	}
}
