package com.desafio.matheuslf.demo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.desafio.matheuslf.demo.model.Task;
import com.desafio.matheuslf.demo.model.Task.Priority;
import com.desafio.matheuslf.demo.model.Task.Status;

public interface TaskRepository extends JpaRepository<Task, Long> {

    @Query("SELECT t FROM Task t WHERE " +
        "(:status IS NULL OR t.status = :status) AND " +
        "(:priority IS NULL OR t.priority = :priority) AND " +
        "(:projectId IS NULL OR t.project.id = :projectId)")
    Page<Task> findByFilters(
        @Param("status") Status status,
        @Param("priority") Priority priority,
        @Param("projectId") Long projectId,
        Pageable pageable
    );
}
