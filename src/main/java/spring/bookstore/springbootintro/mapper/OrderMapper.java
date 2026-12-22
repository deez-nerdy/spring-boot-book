package spring.bookstore.springbootintro.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import spring.bookstore.springbootintro.dto.response.CreateOrderResponseDto;
import spring.bookstore.springbootintro.dto.response.OrderResponseDto;
import spring.bookstore.springbootintro.model.Order;
import spring.bookstore.springbootintro.model.ShoppingCart;

@Mapper(componentModel = "spring", uses = OrderItemMapper.class)
public interface OrderMapper {
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "status", source = "status.statusName")
    OrderResponseDto toDto(Order order);

    CreateOrderResponseDto toCreateOrderResponseDto(Order order);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderItems", source = "items")
    Order toOrderFromShoppingCart(ShoppingCart shoppingCart);
}
