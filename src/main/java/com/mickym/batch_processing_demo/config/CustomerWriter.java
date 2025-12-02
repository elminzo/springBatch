package com.mickym.batch_processing_demo.config;

import com.mickym.batch_processing_demo.entity.Customer;
import com.mickym.batch_processing_demo.repository.CustomerRepository;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerWriter implements ItemWriter<Customer> {

    @Autowired
    private CustomerRepository customerRepository;


    @Override
    public void write(Chunk<? extends Customer> chunk) throws Exception {
        System.out.println("Thread name: "+Thread.currentThread().getName());
        customerRepository.saveAll(chunk);
    }
}