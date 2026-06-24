package com.bookstore.util;

import com.bookstore.model.Book;
import com.bookstore.model.User;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedUsers();
        seedBooks();
        log.info("Sample data loaded. H2 Console: http://localhost:8080/h2-console");
        log.info("Admin login: admin@bookstore.com / admin123");
        log.info("Customer login: customer@example.com / customer123");
    }

    private void seedUsers() {
        if (userRepository.count() == 0) {
            userRepository.save(User.builder()
                    .firstName("Admin")
                    .lastName("User")
                    .email("admin@bookstore.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(User.Role.ADMIN)
                    .build());

            userRepository.save(User.builder()
                    .firstName("John")
                    .lastName("Doe")
                    .email("customer@example.com")
                    .password(passwordEncoder.encode("customer123"))
                    .phone("+1-555-0100")
                    .role(User.Role.CUSTOMER)
                    .build());

            log.info("Seeded 2 users");
        }
    }

    private void seedBooks() {
        if (bookRepository.count() == 0) {
            bookRepository.save(Book.builder()
                    .title("Clean Code")
                    .author("Robert C. Martin")
                    .isbn("978-0132350884")
                    .price(new BigDecimal("39.99"))
                    .stockQuantity(50)
                    .genre("Technology")
                    .publisher("Prentice Hall")
                    .publishedDate(LocalDate.of(2008, 8, 1))
                    .description("A handbook of agile software craftsmanship.")
                    .build());

            bookRepository.save(Book.builder()
                    .title("The Great Gatsby")
                    .author("F. Scott Fitzgerald")
                    .isbn("978-0743273565")
                    .price(new BigDecimal("12.99"))
                    .stockQuantity(100)
                    .genre("Fiction")
                    .publisher("Scribner")
                    .publishedDate(LocalDate.of(1925, 4, 10))
                    .description("A story of the fabulously wealthy Jay Gatsby.")
                    .build());

            bookRepository.save(Book.builder()
                    .title("Sapiens")
                    .author("Yuval Noah Harari")
                    .isbn("978-0062316110")
                    .price(new BigDecimal("18.99"))
                    .stockQuantity(75)
                    .genre("Non-Fiction")
                    .publisher("Harper")
                    .publishedDate(LocalDate.of(2015, 2, 10))
                    .description("A brief history of humankind.")
                    .build());

            bookRepository.save(Book.builder()
                    .title("Effective Java")
                    .author("Joshua Bloch")
                    .isbn("978-0134685991")
                    .price(new BigDecimal("49.99"))
                    .stockQuantity(30)
                    .genre("Technology")
                    .publisher("Addison-Wesley")
                    .publishedDate(LocalDate.of(2018, 1, 6))
                    .description("Best practices for the Java platform.")
                    .build());

            bookRepository.save(Book.builder()
                    .title("To Kill a Mockingbird")
                    .author("Harper Lee")
                    .isbn("978-0061935466")
                    .price(new BigDecimal("14.99"))
                    .stockQuantity(60)
                    .genre("Fiction")
                    .publisher("HarperCollins")
                    .publishedDate(LocalDate.of(1960, 7, 11))
                    .description("A gripping story of racial injustice and moral growth.")
                    .build());

            log.info("Seeded 5 books");
        }
    }
}
