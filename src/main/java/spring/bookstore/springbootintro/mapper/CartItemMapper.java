package spring.bookstore.springbootintro.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import spring.bookstore.springbootintro.dto.response.CartItemResponseDto;
import spring.bookstore.springbootintro.model.CartItem;

@Mapper(componentModel = "spring")
public interface CartItemMapper {
    @Mapping(target = "itemId", source = "id")
    @Mapping(target = "bookId", source = "book.id")
    @Mapping(target = "bookTitle", source = "book.title")
    CartItemResponseDto toDto(CartItem cartItem);
}
