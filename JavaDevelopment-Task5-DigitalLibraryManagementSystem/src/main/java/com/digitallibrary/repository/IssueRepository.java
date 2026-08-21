package com.digitallibrary.repository;

import com.digitallibrary.entity.*;
import org.springframework.data.jpa.repository.*;
import java.util.*;

public interface IssueRepository extends JpaRepository<IssueRecord, Long> {
    List<IssueRecord> findByUserIdOrderByIssueDateDesc(Long id);

    List<IssueRecord> findAllByOrderByIssueDateDesc();

    boolean existsByUserIdAndBookIdAndStatus(Long userId, Long bookId, IssueRecord.Status status);

    boolean existsByBookIdAndStatus(Long bookId, IssueRecord.Status status);
}
