package spring.bookstore.springbootintro.service.shopping.cart;

import spring.bookstore.springbootintro.dto.request.CartItemRequestDto;
import spring.bookstore.springbootintro.dto.request.CartItemUpdateRequestDto;
import spring.bookstore.springbootintro.dto.response.ShoppingCartResponseDto;

public interface ShoppingCartService {

    ShoppingCartResponseDto get(String email);

    ShoppingCartResponseDto addBook(CartItemRequestDto cartItemDto, String email);

    ShoppingCartResponseDto update(Long itemId, CartItemUpdateRequestDto requestDto, String email);

    void delete(Long itemId, String email);
}
