package com.desafio.matheuslf.demo.service;

import com.desafio.matheuslf.demo.dto.ProjectRequestDTO;
import com.desafio.matheuslf.demo.dto.ProjectResponseDTO;
import com.desafio.matheuslf.demo.exception.ResourceNotFoundException;
import com.desafio.matheuslf.demo.mapper.ProjectMapper;
import com.desafio.matheuslf.demo.model.Project;
import com.desafio.matheuslf.demo.repository.ProjectRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectMapper projectMapper;

    private final ProjectRepository projectRepository;

    @Transactional
    public ProjectResponseDTO createProject(ProjectRequestDTO projectRequestDTO) {
        Project project = projectMapper.toEntity(projectRequestDTO);
        Project savedProject = projectRepository.save(project);
        return projectMapper.toResponseDTO(savedProject);
    }

    public Page<ProjectResponseDTO> getAllProjects(Pageable pageable) {
        return projectRepository.findAll(pageable).map(projectMapper::toResponseDTO);
    }

    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
    }
}
