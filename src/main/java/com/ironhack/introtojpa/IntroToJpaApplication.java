package com.ironhack.introtojpa;

import com.ironhack.introtojpa.model.Customer;
import com.ironhack.introtojpa.model.CustomerStatus;
import com.ironhack.introtojpa.model.Flight;
import com.ironhack.introtojpa.model.FlightBooking;
import com.ironhack.introtojpa.repository.CustomerRepository;
import com.ironhack.introtojpa.repository.FlightBookingRepository;
import com.ironhack.introtojpa.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class IntroToJpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(IntroToJpaApplication.class, args);
	}

	@Bean
	CommandLineRunner run(CustomerRepository customerRepo,
						  FlightRepository flightRepo,
						  FlightBookingRepository bookingRepo) {
		return args -> {
			// 3 customers
			Customer alice = customerRepo.save(new Customer("Alice", CustomerStatus.GOLD, 120000));
			Customer bob = customerRepo.save(new Customer("Bob", CustomerStatus.SILVER, 45000));
			Customer carol = customerRepo.save(new Customer("Carol", CustomerStatus.NONE, 3000));

			// 3 flights
			Flight flight1 = flightRepo.save(new Flight("AB123", "Boeing 747", 400, 300));
			Flight flight2 = flightRepo.save(new Flight("CD456", "Airbus A330", 236, 4370));
			Flight flight3 = flightRepo.save(new Flight("EF789", "Boeing 777", 264, 1765));

			// 3 bookings
			bookingRepo.save(new FlightBooking(alice.getId(), flight1.getId()));
			bookingRepo.save(new FlightBooking(alice.getId(), flight2.getId()));
			bookingRepo.save(new FlightBooking(bob.getId(), flight3.getId()));

			// Query methods
			System.out.println("--- Customers with status GOLD ---");
			customerRepo.findByStatus(CustomerStatus.GOLD).forEach(System.out::println);

			System.out.println("--- Customers with more than 100000 miles ---");
			customerRepo.findByTotalMileageGreaterThan(100000).forEach(System.out::println);

			System.out.println("--- Bookings of customer " + alice.getName() + " ---");
			bookingRepo.findByCustomerId(alice.getId()).forEach(System.out::println);

			System.out.println("--- Bookings of flight " + flight1.getFlightNumber() + " ---");
			bookingRepo.findByFlightId(flight1.getId()).forEach(System.out::println);
		};
	}

}
