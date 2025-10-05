package com.back.workback.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.back.workback.model.Work;

public interface WorkRepository extends JpaRepository<Work, Long> {
    List<Work> findByUserId(Long userId);
}