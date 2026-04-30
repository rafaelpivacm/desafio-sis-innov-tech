package com.desafio.matheuslf.demo.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.desafio.matheuslf.demo.dto.ProjectRequestDTO;
import com.desafio.matheuslf.demo.dto.ProjectResponseDTO;
import com.desafio.matheuslf.demo.model.Project;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponseDTO toResponseDTO(Project project);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "startDate", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    Project toEntity(ProjectRequestDTO projectRequestDTO);
}
