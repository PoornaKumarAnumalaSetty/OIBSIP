package com.digitallibrary.repository;

import com.digitallibrary.entity.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface ContactRepository extends JpaRepository<ContactMessage, Long> {
    List<ContactMessage> findAllByOrderByCreatedAtDesc();
}
