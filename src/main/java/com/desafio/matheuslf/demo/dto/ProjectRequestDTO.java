package com.desafio.matheuslf.demo.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProjectRequestDTO(
    @NotBlank @Size(min = 3, max = 100) String name,
    String description,
    LocalDate endDate
) {}
