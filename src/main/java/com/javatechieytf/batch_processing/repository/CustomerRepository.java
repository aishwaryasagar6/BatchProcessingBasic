package com.javatechieytf.batch_processing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javatechieytf.batch_processing.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {

}
