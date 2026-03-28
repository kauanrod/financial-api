package kauanrod.pvvcopias.dto;

import jakarta.validation.constraints.NotBlank;

public record CustomerRequest(

        @NotBlank(message = "Name is required")
        String name,
        String phone,
        String notes
) {}