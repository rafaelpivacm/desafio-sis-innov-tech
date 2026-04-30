package com.desafio.matheuslf.demo.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.desafio.matheuslf.demo.dto.TaskRequestDTO;
import com.desafio.matheuslf.demo.dto.TaskResponseDTO;
import com.desafio.matheuslf.demo.dto.TaskStatusRequestDTO;
import com.desafio.matheuslf.demo.model.Task.Priority;
import com.desafio.matheuslf.demo.model.Task.Status;
import com.desafio.matheuslf.demo.service.TaskService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponseDTO> create(@RequestBody @Valid TaskRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Void> statusChange(@PathVariable Long id, @RequestBody @Valid TaskStatusRequestDTO dto) {
        taskService.updateTaskStatus(id, dto.status());
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Page<TaskResponseDTO>> findAll(
        @RequestParam(required = false) Status status,
        @RequestParam(required = false) Priority priority,
        @RequestParam(required = false) Long projectId,
        @PageableDefault(size = 10) Pageable pageable
    ) {
        return ResponseEntity.ok(taskService.searchTasks(status, priority, projectId, pageable));
    }

    
}
