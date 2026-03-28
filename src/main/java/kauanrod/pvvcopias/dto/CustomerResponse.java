package kauanrod.pvvcopias.dto;

public record CustomerResponse(
        Long id,
        String name,
        String phone,
        String notes
) {}