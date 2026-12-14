package spring.bookstore.springbootintro.service.shopping.cart;

import spring.bookstore.springbootintro.dto.response.ShoppingCartResponseDto;

public interface ShoppingCartService {
    void save();

    ShoppingCartResponseDto get(String email);

    void addBook(Long bookId, int quantity, String email);

    void update(Long itemId, int newQuantity, String email);

    void delete(Long itemId, String email);
}
