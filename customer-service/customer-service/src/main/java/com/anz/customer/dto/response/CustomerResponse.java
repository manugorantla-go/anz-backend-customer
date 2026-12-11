package com.anz.customer.dto.response;

import com.anz.customer.entity.CustomerStatus;

public record CustomerResponse(
        String customerNumber,
        String businessName,
        CustomerStatus status
) {
}
