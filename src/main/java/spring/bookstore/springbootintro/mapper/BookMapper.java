package spring.bookstore.springbootintro.mapper;

import java.util.stream.Collectors;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import spring.bookstore.springbootintro.dto.request.CreateBookRequestDto;
import spring.bookstore.springbootintro.dto.response.BookDto;
import spring.bookstore.springbootintro.dto.response.BookDtoWithoutCategoryIds;
import spring.bookstore.springbootintro.model.Book;
import spring.bookstore.springbootintro.model.Category;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDto toBookDto(Book book);

    Book toModel(CreateBookRequestDto requestBookDto);

    BookDtoWithoutCategoryIds toBookDtoWithoutCategoryIds(Book book);

    void updateBookFromCreateBookRequestDto(CreateBookRequestDto requestBookDto,
                                            @MappingTarget Book book);

    @AfterMapping
    default void setCategoryIds(@MappingTarget BookDto bookDto, Book book) {
        bookDto.setCategoryIds(book.getCategories()
                .stream()
                .map(Category::getId)
                .collect(Collectors.toSet()));
    }
}
