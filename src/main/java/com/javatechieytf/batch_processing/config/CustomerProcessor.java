package com.javatechieytf.batch_processing.config;
//import com.javatechie.spring.batch.entity.Customer;
import org.springframework.batch.item.ItemProcessor;

import com.javatechieytf.batch_processing.entity.Customer;

public class CustomerProcessor implements ItemProcessor<Customer, Customer> {

	public Customer process(Customer customer) {
	    if (customer.getId() == null || customer.getFirstName() == null || customer.getFirstName().isBlank()) {
	        return null; // skip this record
	    }
	    return customer;
	}
    }
