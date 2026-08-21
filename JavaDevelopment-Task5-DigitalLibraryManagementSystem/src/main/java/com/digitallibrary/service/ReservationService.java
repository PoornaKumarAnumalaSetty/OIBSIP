package com.digitallibrary.service;

import com.digitallibrary.entity.*;
import com.digitallibrary.exception.*;
import com.digitallibrary.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ReservationService {
    private final ReservationRepository reservations;
    private final BookRepository books;

    public ReservationService(ReservationRepository r, BookRepository b) {
        reservations = r;
        books = b;
    }

    public List<Reservation> all() {
        return reservations.findAllByOrderByReservationDateAsc();
    }

    public List<Reservation> mine(User u) {
        return reservations.findByUserIdOrderByReservationDateDesc(u.getId());
    }

    public Reservation create(Long bookId, User u) {
        Book b = books.findById(bookId).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        if (b.getAvailableQuantity() > 0)
            throw new BusinessException("Reservations are only allowed when the book is unavailable");
        if (reservations.findByUserIdAndBookIdAndStatus(u.getId(), bookId, Reservation.Status.ACTIVE).isPresent())
            throw new BusinessException("An active reservation already exists");
        Reservation r = new Reservation();
        r.setUser(u);
        r.setBook(b);
        return reservations.save(r);
    }

    public void cancel(Long id, User u, boolean admin) {
        Reservation r = reservations.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found"));
        if (!admin && !r.getUser().getId().equals(u.getId()))
            throw new BusinessException("You may only cancel your own reservation");
        if (r.getStatus() != Reservation.Status.ACTIVE)
            throw new BusinessException("Only active reservations can be cancelled");
        r.setStatus(Reservation.Status.CANCELLED);
        reservations.save(r);
    }
}
