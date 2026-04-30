package com.desafio.matheuslf.demo.service;


import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.desafio.matheuslf.demo.dto.ProjectRequestDTO;
import com.desafio.matheuslf.demo.dto.ProjectResponseDTO;
import com.desafio.matheuslf.demo.exception.ResourceNotFoundException;
import com.desafio.matheuslf.demo.mapper.ProjectMapper;
import com.desafio.matheuslf.demo.model.Project;
import com.desafio.matheuslf.demo.repository.ProjectRepository;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private ProjectMapper projectMapper;

    @InjectMocks
    private ProjectService projectService;

    @Test
    @DisplayName("Quando mandar um ProjectRequestDTO deve gerar um ProjectResponseDTO com os dados corretos")
    void createProject_ShouldReturnResponseDTO_WhenDataIsValid () {

        ProjectRequestDTO request = new ProjectRequestDTO("novo projeto", "teste", null);
        Project project = new Project();
        project.setName("novo projeto");
        ProjectResponseDTO response = new ProjectResponseDTO(1L,"novo projeto","teste", null,null);

        Mockito.when(projectMapper.toEntity(request)).thenReturn(project);
        Mockito.when(projectRepository.save(project)).thenReturn(project);
        Mockito.when(projectMapper.toResponseDTO(project)).thenReturn(response);

        ProjectResponseDTO actualResponse = projectService.createProject(request);

        Assertions.assertNotNull(actualResponse);
        Assertions.assertEquals("novo projeto", actualResponse.name());

        Mockito.verify(projectRepository).save(project);
    }

    @Test
    @DisplayName("Quando verificar o id 99 deve gerar um resourceNotFoundException")
    void shouldReturnResourceNotFoundException () {
        
        Mockito.when(projectRepository.findById(99L)).thenReturn(Optional.empty());

        Assertions.assertThrows(ResourceNotFoundException.class, () -> projectService.getProjectById(99L));
    }

    
}
