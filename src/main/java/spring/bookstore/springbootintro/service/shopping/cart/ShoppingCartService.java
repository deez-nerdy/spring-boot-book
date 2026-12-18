package spring.bookstore.springbootintro.service.shopping.cart;

import spring.bookstore.springbootintro.dto.request.CartItemRequestDto;
import spring.bookstore.springbootintro.dto.request.CartItemUpdateRequestDto;
import spring.bookstore.springbootintro.dto.response.ShoppingCartResponseDto;
import spring.bookstore.springbootintro.model.User;

public interface ShoppingCartService {
    void bindToUser(User user);

    ShoppingCartResponseDto get(String email);

    ShoppingCartResponseDto addBook(CartItemRequestDto cartItemDto, String email);

    ShoppingCartResponseDto update(Long itemId, CartItemUpdateRequestDto requestDto, String email);

    void delete(Long itemId, String email);
}
