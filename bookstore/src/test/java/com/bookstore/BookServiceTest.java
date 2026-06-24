package com.bookstore;

import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.model.Book;
import com.bookstore.repository.BookRepository;
import com.bookstore.service.BookService;
import com.bookstore.util.BookDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book sampleBook;

    @BeforeEach
    void setUp() {
        sampleBook = Book.builder()
                .id(1L)
                .title("Test Book")
                .author("Test Author")
                .isbn("978-0000000000")
                .price(new BigDecimal("29.99"))
                .stockQuantity(10)
                .genre("Fiction")
                .build();
    }

    @Test
    void getBookById_shouldReturnBook_whenExists() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(sampleBook));

        BookDTO.Response result = bookService.getBookById(1L);

        assertThat(result.getTitle()).isEqualTo("Test Book");
        assertThat(result.getAuthor()).isEqualTo("Test Author");
        assertThat(result.isInStock()).isTrue();
    }

    @Test
    void getBookById_shouldThrow_whenNotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.getBookById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void createBook_shouldThrow_whenIsbnExists() {
        BookDTO.Request request = new BookDTO.Request();
        request.setTitle("Duplicate");
        request.setAuthor("Author");
        request.setIsbn("978-0000000000");
        request.setPrice(new BigDecimal("19.99"));

        when(bookRepository.existsByIsbn("978-0000000000")).thenReturn(true);

        assertThatThrownBy(() -> bookService.createBook(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("978-0000000000");
    }

    @Test
    void createBook_shouldSave_whenValid() {
        BookDTO.Request request = new BookDTO.Request();
        request.setTitle("New Book");
        request.setAuthor("New Author");
        request.setIsbn("978-1111111111");
        request.setPrice(new BigDecimal("24.99"));
        request.setStockQuantity(5);

        when(bookRepository.existsByIsbn("978-1111111111")).thenReturn(false);
        when(bookRepository.save(any(Book.class))).thenReturn(sampleBook);

        BookDTO.Response result = bookService.createBook(request);

        assertThat(result).isNotNull();
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    void deleteBook_shouldThrow_whenNotFound() {
        when(bookRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> bookService.deleteBook(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
