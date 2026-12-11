package com.anz.customer.service;

import com.anz.customer.dto.request.CustomerRequest;
import com.anz.customer.dto.response.CustomerResponse;
import com.anz.customer.entity.Customer;
import com.anz.customer.entity.CustomerStatus;
import com.anz.customer.mapper.CustomerMapper;
import com.anz.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService{

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerResponse createCustomer(CustomerRequest request) {

        if(customerRepository.existsByCustomerNumber(request.customerNumber())){
            throw new IllegalArgumentException("User already existing");
        }

        Customer customer= Customer.builder()
        .customerNumber(request.customerNumber())
        .businessName(request.businessName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .customerType(request.customerType())
                .status(CustomerStatus.ACTIVE)
                .build();

        Customer savedCustomer=customerRepository.save(customer);

        return customerMapper.toResponse(savedCustomer);
    }
}
