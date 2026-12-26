package tn.iit.sales.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ClientDto(Long id, @NotBlank String name, @NotBlank @Email String email,
                        String phone, String address) {}