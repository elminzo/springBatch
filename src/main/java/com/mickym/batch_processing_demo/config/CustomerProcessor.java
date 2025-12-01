package com.mickym.batch_processing_demo.config;

import com.mickym.batch_processing_demo.entity.Customer;
import org.springframework.batch.infrastructure.item.ItemProcessor;


public class CustomerProcessor implements ItemProcessor<Customer,Customer> {

    @Override
    public Customer process(Customer customer) throws Exception {
//        if(customer.getCountry().equals("United States")) {
            return customer;
//        }else{
//            return null;
//        }
    }
}
