package com.anz.customer.service;

import com.anz.customer.dto.request.CustomerRequest;
import com.anz.customer.dto.response.CustomerResponse;

public interface CustomerService {
    CustomerResponse createCustomer(CustomerRequest request);
}
