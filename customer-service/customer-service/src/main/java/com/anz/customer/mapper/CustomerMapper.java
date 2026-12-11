package com.anz.customer.mapper;

import com.anz.customer.dto.response.CustomerResponse;
import com.anz.customer.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public CustomerResponse toResponse(Customer customer){

        return new CustomerResponse(customer.getCustomerNumber(),
                customer.getBusinessName(),
                customer.getStatus());
    }
}
