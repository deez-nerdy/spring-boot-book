package spring.bookstore.springbootintro.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import spring.bookstore.springbootintro.dto.response.OrderItemResponseDto;
import spring.bookstore.springbootintro.model.CartItem;
import spring.bookstore.springbootintro.model.OrderItem;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {
    @Mapping(target = "bookId", source = "book.id")
    OrderItemResponseDto toDto(OrderItem orderItem);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "price", source = "book.price")
    OrderItem toOrderItemFromCartItem(CartItem cartItem);
}
