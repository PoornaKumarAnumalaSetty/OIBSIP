package com.digitallibrary.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
public class Reservation {
    public enum Status {
        ACTIVE, FULFILLED, CANCELLED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private User user;
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Book book;
    private LocalDateTime reservationDate;
    @Enumerated(EnumType.STRING)
    private Status status = Status.ACTIVE;

    @PrePersist
    void onCreate() {
        reservationDate = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User v) {
        user = v;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book v) {
        book = v;
    }

    public LocalDateTime getReservationDate() {
        return reservationDate;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status v) {
        status = v;
    }
}
