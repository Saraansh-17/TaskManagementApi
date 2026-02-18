package com.example.company.repository;

import com.example.company.entity.Task;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface TaskRepo extends JpaRepository<Task,Long> {
    Page<Task> findByTaskNameContainingIgnoreCase(String key, Pageable pageRequest);

    @Modifying(clearAutomatically = true)
    @Transactional
    @Query("""
        UPDATE Task t 
        SET t.status = :newStatus 
        WHERE t.status = :oldStatus
        AND (:beforeDate IS NULL OR t.compDate < :beforeDate)
    """)
    int updateStatusByCompDateBefore( @Param("oldStatus") String oldStatus, @Param("newStatus") String newStatus, @Param("beforeDate") LocalDateTime beforeDate);
}
