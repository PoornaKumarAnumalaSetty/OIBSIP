package com.digitallibrary.config;

import com.digitallibrary.entity.*;
import com.digitallibrary.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.*;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seed(UserRepository users, BookRepository books, PasswordEncoder encoder) {
        return args -> {
            if (!users.existsByEmailIgnoreCase("admin@library.com")) {
                User a = new User();
                a.setName("Library Administrator");
                a.setEmail("admin@library.com");
                a.setPassword(encoder.encode("admin123"));
                a.setRole(User.Role.ADMIN);
                users.save(a);
            }
            if (books.count() == 0) {
                List<Book> sample = new ArrayList<>();
                sample.add(book("Effective Java", "Joshua Bloch", "9780134685991", "Java", 3));
                sample.add(book("Clean Code", "Robert C. Martin", "9780132350884", "Programming", 4));
                sample.add(book("Database System Concepts", "Abraham Silberschatz", "9780078022159", "Database", 2));
                sample.add(
                        book("Designing with Web Standards", "Jeffrey Zeldman", "9780321616952", "Web Development", 2));
                sample.add(book("Artificial Intelligence: A Modern Approach", "Stuart Russell", "9780134610993",
                        "Artificial Intelligence", 1));
                sample.add(
                        book("Introduction to Algorithms", "Thomas H. Cormen", "9780262046305", "Data Structures", 3));
                sample.add(book("Computer Networks", "Andrew S. Tanenbaum", "9780132126953", "Computer Science", 2));
                sample.add(book("The Pragmatic Programmer", "David Thomas", "9780135957059", "Programming", 5));
                sample.add(book("Head First Java", "Kathy Sierra", "9780596009205", "Java", 0));
                books.saveAll(sample);
            }
        };
    }

    private Book book(String t, String a, String i, String c, int q) {
        Book b = new Book();
        b.setTitle(t);
        b.setAuthor(a);
        b.setIsbn(i);
        b.setCategory(c);
        b.setQuantity(q);
        b.setAvailableQuantity(q);
        return b;
    }
}
