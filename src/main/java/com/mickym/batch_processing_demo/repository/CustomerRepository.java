package com.mickym.batch_processing_demo.repository;

import com.mickym.batch_processing_demo.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
