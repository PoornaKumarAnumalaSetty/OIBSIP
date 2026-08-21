package com.digitallibrary.repository;

import com.digitallibrary.entity.Fine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface FineRepository extends JpaRepository<Fine, Long> {
    List<Fine> findByUserIdOrderByCreatedAtDesc(Long id);

    boolean existsByIssueRecordId(Long id);
}
