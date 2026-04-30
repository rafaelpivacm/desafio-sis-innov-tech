package com.desafio.matheuslf.demo.dto;


import java.time.LocalDate;


public record ProjectResponseDTO(
    Long id,
    String name,
    String description,
    LocalDate startDate,
    LocalDate endDate
) {}
