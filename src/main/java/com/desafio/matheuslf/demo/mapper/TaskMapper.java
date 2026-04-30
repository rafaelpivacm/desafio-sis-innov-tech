package com.desafio.matheuslf.demo.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.desafio.matheuslf.demo.dto.TaskRequestDTO;
import com.desafio.matheuslf.demo.dto.TaskResponseDTO;
import com.desafio.matheuslf.demo.model.Task;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    @Mapping(source = "project.id", target = "projectId")
    TaskResponseDTO toResponseDTO(Task task);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "project", ignore = true)
    Task toEntity(TaskRequestDTO taskRequestDTO);
}
