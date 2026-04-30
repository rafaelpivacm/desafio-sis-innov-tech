package com.desafio.matheuslf.demo.dto;

import java.time.LocalDate;


import com.desafio.matheuslf.demo.model.Task.Priority;
import com.desafio.matheuslf.demo.model.Task.Status;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TaskRequestDTO(
    @NotBlank @Size(min = 3, max = 100) String title,
    String description,
    @NotNull Status status,
    @NotNull Priority priority,
    LocalDate dueDate,
    @NotNull Long projectId
) {}
