package com.digitallibrary.repository;

import com.digitallibrary.entity.Book;
import org.springframework.data.jpa.repository.*;
import java.util.*;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByIsbn(String isbn);

    boolean existsByIsbn(String isbn);

    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author);

    List<Book> findByCategoryIgnoreCase(String category);
}
