package com.ironhack.introtojpa.repository;

import com.ironhack.introtojpa.model.Customer;
import com.ironhack.introtojpa.model.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    List<Customer> findByStatus(CustomerStatus status);

    // Extra practice: customers with more than the given miles flown
    List<Customer> findByTotalMileageGreaterThan(Integer totalMileage);
}
