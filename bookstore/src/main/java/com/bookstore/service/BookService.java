package com.bookstore.service;

import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.model.Book;
import com.bookstore.repository.BookRepository;
import com.bookstore.util.BookDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

    private final BookRepository bookRepository;

    public Page<BookDTO.Response> getAllBooks(Pageable pageable) {
        return bookRepository.findAll(pageable).map(this::toResponse);
    }

    public BookDTO.Response getBookById(Long id) {
        return bookRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));
    }

    public BookDTO.Response getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ISBN: " + isbn));
    }

    public Page<BookDTO.Response> searchBooks(String keyword, Pageable pageable) {
        return bookRepository.searchBooks(keyword, pageable).map(this::toResponse);
    }

    public Page<BookDTO.Response> getBooksByGenre(String genre, Pageable pageable) {
        return bookRepository.findByGenreIgnoreCase(genre, pageable).map(this::toResponse);
    }

    public Page<BookDTO.Response> getBooksByAuthor(String author, Pageable pageable) {
        return bookRepository.findByAuthorContainingIgnoreCase(author, pageable).map(this::toResponse);
    }

    public Page<BookDTO.Response> getBooksByPriceRange(BigDecimal min, BigDecimal max, Pageable pageable) {
        return bookRepository.findByPriceRange(min, max, pageable).map(this::toResponse);
    }

    public BookDTO.Response createBook(BookDTO.Request request) {
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new IllegalArgumentException("A book with ISBN " + request.getIsbn() + " already exists");
        }
        Book book = toEntity(request);
        return toResponse(bookRepository.save(book));
    }

    public BookDTO.Response updateBook(Long id, BookDTO.Request request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setPrice(request.getPrice());
        book.setStockQuantity(request.getStockQuantity());
        book.setDescription(request.getDescription());
        book.setGenre(request.getGenre());
        book.setPublisher(request.getPublisher());
        book.setPublishedDate(request.getPublishedDate());
        book.setCoverImageUrl(request.getCoverImageUrl());

        return toResponse(bookRepository.save(book));
    }

    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book", id);
        }
        bookRepository.deleteById(id);
    }

    public BookDTO.Response updateStock(Long id, int quantity) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));
        book.setStockQuantity(quantity);
        return toResponse(bookRepository.save(book));
    }

    // ---- Mappers ----

    private Book toEntity(BookDTO.Request req) {
        return Book.builder()
                .title(req.getTitle())
                .author(req.getAuthor())
                .isbn(req.getIsbn())
                .price(req.getPrice())
                .stockQuantity(req.getStockQuantity())
                .description(req.getDescription())
                .genre(req.getGenre())
                .publisher(req.getPublisher())
                .publishedDate(req.getPublishedDate())
                .coverImageUrl(req.getCoverImageUrl())
                .build();
    }

    public BookDTO.Response toResponse(Book book) {
        BookDTO.Response res = new BookDTO.Response();
        res.setId(book.getId());
        res.setTitle(book.getTitle());
        res.setAuthor(book.getAuthor());
        res.setIsbn(book.getIsbn());
        res.setPrice(book.getPrice());
        res.setStockQuantity(book.getStockQuantity());
        res.setDescription(book.getDescription());
        res.setGenre(book.getGenre());
        res.setPublisher(book.getPublisher());
        res.setPublishedDate(book.getPublishedDate());
        res.setCoverImageUrl(book.getCoverImageUrl());
        res.setInStock(book.getStockQuantity() > 0);
        return res;
    }
}
