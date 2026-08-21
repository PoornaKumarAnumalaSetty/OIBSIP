package com.digitallibrary.service;

import com.digitallibrary.entity.*;
import com.digitallibrary.exception.*;
import com.digitallibrary.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Service
public class IssueService {
    private final IssueRepository issues;
    private final BookRepository books;
    private final FineRepository fines;
    private final ReservationRepository reservations;

    public IssueService(IssueRepository i, BookRepository b, FineRepository f, ReservationRepository r) {
        issues = i;
        books = b;
        fines = f;
        reservations = r;
    }

    public List<IssueRecord> all() {
        return issues.findAllByOrderByIssueDateDesc();
    }

    public List<IssueRecord> mine(User u) {
        return issues.findByUserIdOrderByIssueDateDesc(u.getId());
    }

    @Transactional
    public IssueRecord issue(Long bookId, User u) {
        Book b = books.findById(bookId).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        if (b.getAvailableQuantity() <= 0)
            throw new BusinessException("Book is currently unavailable");
        if (issues.existsByUserIdAndBookIdAndStatus(u.getId(), bookId, IssueRecord.Status.ISSUED))
            throw new BusinessException("You already have this book issued");
        b.setAvailableQuantity(b.getAvailableQuantity() - 1);
        books.save(b);
        IssueRecord x = new IssueRecord();
        x.setUser(u);
        x.setBook(b);
        x.setIssueDate(LocalDate.now());
        x.setDueDate(LocalDate.now().plusDays(14));
        return issues.save(x);
    }

    @Transactional
    public IssueRecord returnBook(Long id, User actor, boolean admin) {
        IssueRecord x = issues.findById(id).orElseThrow(() -> new ResourceNotFoundException("Issue record not found"));
        if (!admin && !x.getUser().getId().equals(actor.getId()))
            throw new BusinessException("You may only return your own books");
        if (x.getStatus() != IssueRecord.Status.ISSUED)
            throw new BusinessException("Book has already been returned");
        x.setReturnDate(LocalDate.now());
        x.setStatus(IssueRecord.Status.RETURNED);
        Book b = x.getBook();
        b.setAvailableQuantity(Math.min(b.getQuantity(), b.getAvailableQuantity() + 1));
        books.save(b);
        long overdue = Math.max(0, Period.between(x.getDueDate(), x.getReturnDate()).getDays());
        if (overdue > 0 && !fines.existsByIssueRecordId(x.getId())) {
            Fine f = new Fine();
            f.setIssueRecord(x);
            f.setUser(x.getUser());
            f.setDaysOverdue(overdue);
            f.setAmount(BigDecimal.valueOf(overdue * 5L));
            fines.save(f);
        }
        reservations.findByBookIdAndStatusOrderByReservationDateAsc(b.getId(), Reservation.Status.ACTIVE).stream()
                .findFirst().ifPresent(r -> {
                    r.setStatus(Reservation.Status.FULFILLED);
                    reservations.save(r);
                });
        return issues.save(x);
    }
}
