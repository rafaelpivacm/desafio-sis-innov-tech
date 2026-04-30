package com.desafio.matheuslf.demo.dto;

import java.time.LocalDate;

import com.desafio.matheuslf.demo.model.Task.Priority;
import com.desafio.matheuslf.demo.model.Task.Status;

public record TaskResponseDTO(
    Long id,
    String title,
    String description,
    Status status,
    Priority priority,
    LocalDate dueDate,
    Long projectId
) {}
