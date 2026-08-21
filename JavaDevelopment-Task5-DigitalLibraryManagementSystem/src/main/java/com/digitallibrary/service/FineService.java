package com.digitallibrary.service;

import com.digitallibrary.entity.*;
import com.digitallibrary.exception.*;
import com.digitallibrary.repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;

@Service
public class FineService {
    private final FineRepository fines;

    public FineService(FineRepository f) {
        fines = f;
    }

    public List<Fine> all() {
        return fines.findAll();
    }

    public List<Fine> mine(User u) {
        return fines.findByUserIdOrderByCreatedAtDesc(u.getId());
    }

    public Fine pay(Long id) {
        Fine f = fines.findById(id).orElseThrow(() -> new ResourceNotFoundException("Fine not found"));
        if (f.getStatus() == Fine.Status.PAID)
            throw new BusinessException("Fine has already been paid");
        f.setStatus(Fine.Status.PAID);
        f.setPaidAt(LocalDate.now());
        return fines.save(f);
    }
}
