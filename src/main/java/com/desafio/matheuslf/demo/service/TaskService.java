package com.desafio.matheuslf.demo.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.desafio.matheuslf.demo.dto.TaskRequestDTO;
import com.desafio.matheuslf.demo.dto.TaskResponseDTO;
import com.desafio.matheuslf.demo.exception.ResourceNotFoundException;
import com.desafio.matheuslf.demo.mapper.TaskMapper;
import com.desafio.matheuslf.demo.model.Task;
import com.desafio.matheuslf.demo.model.Task.Priority;
import com.desafio.matheuslf.demo.model.Task.Status;
import com.desafio.matheuslf.demo.repository.TaskRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskMapper taskMapper;

    private final TaskRepository taskRepository;

    private final ProjectService projectService;

    @Transactional
    public TaskResponseDTO createTask(TaskRequestDTO taskRequestDTO) {
        Task task = taskMapper.toEntity(taskRequestDTO);
        task.setProject(projectService.getProjectById(taskRequestDTO.projectId()));
        Task savedTask = taskRepository.save(task);
        return taskMapper.toResponseDTO(savedTask);
    }

    @Transactional
    public void updateTaskStatus(Long taskId, Status status) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        task.setStatus(status);
        taskRepository.save(task);
    }

    @Transactional
    public void deleteTask(Long taskId) {
        if (!taskRepository.existsById(taskId)) {
            throw new ResourceNotFoundException("Task not found with id: " + taskId);
        }
        taskRepository.deleteById(taskId);
    }    

    public Page<TaskResponseDTO> searchTasks(Status status, Priority priority, Long projectId, Pageable pageable) {
        return taskRepository.findByFilters(status, priority, projectId, pageable).map(taskMapper::toResponseDTO);
    }


}
