package spring.bookstore.springbootintro.service.book;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import spring.bookstore.springbootintro.dto.BookSearchParameters;
import spring.bookstore.springbootintro.dto.request.CreateBookRequestDto;
import spring.bookstore.springbootintro.dto.response.BookDto;

public interface BookService {
    BookDto save(CreateBookRequestDto requestBookDto);

    BookDto getById(Long id);

    Page<BookDto> getAll(Pageable pageable);

    Page<BookDto> searchBooks(BookSearchParameters bookSearchParameters, Pageable pageable);

    BookDto updateBookById(Long id, CreateBookRequestDto createBookRequestDto);

    void deleteBookById(Long id);
}
