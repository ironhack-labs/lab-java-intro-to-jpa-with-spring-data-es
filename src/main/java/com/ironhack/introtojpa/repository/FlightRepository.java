package com.ironhack.introtojpa.repository;

import com.ironhack.introtojpa.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightRepository extends JpaRepository<Flight, Integer> {
}
