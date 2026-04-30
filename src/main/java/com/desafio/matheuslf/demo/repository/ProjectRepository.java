package com.desafio.matheuslf.demo.repository;

import com.desafio.matheuslf.demo.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}
