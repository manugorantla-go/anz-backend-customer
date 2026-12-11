package com.anz.customer.dto.request;

import com.anz.customer.entity.CustomerType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CustomerRequest(
        @NotBlank
        @Size(max = 30)
        String customerNumber,

        @NotBlank
        @Size(max = 150)
        String businessName,

        @NotBlank
        @Email
        @Size(max = 150)
        String email,

        @Size(max = 20)
        String phoneNumber,

        @NotNull
        CustomerType customerType
) {
}
