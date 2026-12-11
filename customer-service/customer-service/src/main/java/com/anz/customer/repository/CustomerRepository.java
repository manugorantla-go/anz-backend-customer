package com.anz.customer.repository;

import com.anz.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

    boolean existsByCustomerNumber(String customerNumber);

}
