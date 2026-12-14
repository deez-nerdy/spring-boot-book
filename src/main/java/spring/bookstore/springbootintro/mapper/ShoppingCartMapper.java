package spring.bookstore.springbootintro.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import spring.bookstore.springbootintro.dto.request.ShoppingCartRequestDto;
import spring.bookstore.springbootintro.dto.response.ShoppingCartResponseDto;
import spring.bookstore.springbootintro.model.ShoppingCart;

@Mapper(componentModel = "spring", uses = CartItemMapper.class)
public interface ShoppingCartMapper {
    @Mapping(target = "cartId", source = "id")
    @Mapping(target = "cartItems", source = "items")
    @Mapping(target = "userId", source = "user.id")
    ShoppingCartResponseDto toDto(ShoppingCart shoppingCart);

    ShoppingCart toEntity(ShoppingCartRequestDto shoppingCartRequestDto);
}
