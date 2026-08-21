package com.digitallibrary.service;

import com.digitallibrary.dto.BookRequest;
import com.digitallibrary.entity.*;
import com.digitallibrary.exception.*;
import com.digitallibrary.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class BookService {
    private final BookRepository books;
    private final IssueRepository issues;
    private final ReservationRepository reservations;

    public BookService(BookRepository b, IssueRepository i, ReservationRepository r) {
        books = b;
        issues = i;
        reservations = r;
    }

    public List<Book> all() {
        return books.findAll();
    }

    public Book one(Long id) {
        return books.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
    }

    public List<Book> search(String q) {
        return books.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(q, q);
    }

    public List<Book> category(String c) {
        return books.findByCategoryIgnoreCase(c);
    }

    public Book create(BookRequest r) {
        if (books.existsByIsbn(r.isbn()))
            throw new BusinessException("ISBN is already registered");
        Book b = new Book();
        copy(b, r);
        b.setAvailableQuantity(r.quantity());
        return books.save(b);
    }

    public Book update(Long id, BookRequest r) {
        Book b = one(id);
        if (!b.getIsbn().equals(r.isbn()) && books.existsByIsbn(r.isbn()))
            throw new BusinessException("ISBN is already registered");
        int borrowed = b.getQuantity() - b.getAvailableQuantity();
        if (r.quantity() < borrowed)
            throw new BusinessException("Quantity cannot be less than currently issued copies");
        copy(b, r);
        b.setAvailableQuantity(r.quantity() - borrowed);
        return books.save(b);
    }

    public void delete(Long id) {
        Book b = one(id);
        if (issues.existsByBookIdAndStatus(id, IssueRecord.Status.ISSUED))
            throw new BusinessException("Cannot delete book with active issue records");
        if (!reservations.findByBookIdAndStatusOrderByReservationDateAsc(id, Reservation.Status.ACTIVE).isEmpty())
            throw new BusinessException("Cannot delete book with active reservations");
        books.delete(b);
    }

    private void copy(Book b, BookRequest r) {
        b.setTitle(r.title());
        b.setAuthor(r.author());
        b.setIsbn(r.isbn());
        b.setCategory(r.category());
        b.setQuantity(r.quantity());
    }
}
