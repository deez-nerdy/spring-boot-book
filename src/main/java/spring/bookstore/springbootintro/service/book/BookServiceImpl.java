package spring.bookstore.springbootintro.service.book;

import java.util.HashSet;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.bookstore.springbootintro.dto.BookSearchParameters;
import spring.bookstore.springbootintro.dto.request.CreateBookRequestDto;
import spring.bookstore.springbootintro.dto.response.BookDto;
import spring.bookstore.springbootintro.exception.EntityNotFoundException;
import spring.bookstore.springbootintro.mapper.BookMapper;
import spring.bookstore.springbootintro.model.Book;
import spring.bookstore.springbootintro.model.Category;
import spring.bookstore.springbootintro.repository.book.BookRepository;
import spring.bookstore.springbootintro.repository.book.spec.BookSpecificationBuilder;
import spring.bookstore.springbootintro.repository.category.CategoryRepository;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    private final BookSpecificationBuilder bookSpecificationBuilder;
    private final CategoryRepository categoryRepository;

    @Transactional
    @Override
    public BookDto save(CreateBookRequestDto requestBookDto) {
        Book book = bookMapper.toModel(requestBookDto);

        Set<Category> categories = new HashSet<>(
                categoryRepository.findAllById(requestBookDto.getCategoryIds())
        );
        book.setCategories(categories);

        Book savedBook = bookRepository.save(book);
        return bookMapper.toBookDto(savedBook);
    }

    @Transactional(readOnly = true)
    @Override
    public BookDto getById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(()
                -> new EntityNotFoundException("Can't find book with id: " + id));
        return bookMapper.toBookDto(book);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<BookDto> getAll(Pageable pageable) {
        return bookRepository.findAll(pageable)
                .map(bookMapper::toBookDto);
    }

    @Transactional
    @Override
    public BookDto updateBookById(Long id, CreateBookRequestDto requestBookDto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Can't find book with id: " + id));

        bookMapper.updateBookFromCreateBookRequestDto(requestBookDto, book);

        Set<Category> categories = new HashSet<>(
                categoryRepository.findAllById(requestBookDto.getCategoryIds())
        );
        book.setCategories(categories);

        Book savedBook = bookRepository.save(book);
        return bookMapper.toBookDto(savedBook);
    }

    @Transactional
    @Override
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<BookDto> searchBooks(BookSearchParameters bookSearchParameters, Pageable pageable) {
        Specification<Book> specification = bookSpecificationBuilder.build(bookSearchParameters);
        Page<Book> page = bookRepository.findAll(specification, pageable);
        return page.map(bookMapper::toBookDto);
    }
}
