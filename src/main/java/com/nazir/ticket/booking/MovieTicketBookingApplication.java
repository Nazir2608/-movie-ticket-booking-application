package com.nazir.ticket.booking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

// main app entry point - starts the spring boot app
@SpringBootApplication
@ComponentScan(basePackages = "com.nazir.ticket.booking") // scan our pkg for components
public class MovieTicketBookingApplication {
	// main method - this is where everything begins
	public static void main(String[] args) {
		// fire up the app!
		SpringApplication.run(MovieTicketBookingApplication.class, args);
	}
}