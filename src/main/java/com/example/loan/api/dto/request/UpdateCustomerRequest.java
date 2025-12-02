package com.example.loan.api.dto.request;

import jakarta.validation.constraints.Email;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateCustomerRequest {
    private String firstName;
    private String lastName;
    private String phone;
    @Email
    private String email;
    private String address;
}
