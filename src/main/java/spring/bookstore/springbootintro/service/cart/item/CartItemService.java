package spring.bookstore.springbootintro.service.cart.item;

import java.util.List;
import spring.bookstore.springbootintro.dto.response.CartItemResponseDto;
import spring.bookstore.springbootintro.model.CartItem;

public interface CartItemService {
    void save(CartItem cartItem);

    List<CartItemResponseDto> getAll();

    void update(CartItem cartItem);

    void delete(CartItem cartItem);
}
