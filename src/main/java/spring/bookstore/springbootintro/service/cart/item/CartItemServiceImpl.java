package spring.bookstore.springbootintro.service.cart.item;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.bookstore.springbootintro.dto.response.CartItemResponseDto;
import spring.bookstore.springbootintro.mapper.CartItemMapper;
import spring.bookstore.springbootintro.model.CartItem;
import spring.bookstore.springbootintro.repository.cart.item.CartItemRepository;

@Service
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {
    private CartItemRepository cartItemRepository;
    private CartItemMapper cartItemMapper;

    @Transactional
    @Override
    public void save(CartItem cartItem) {
        cartItemRepository.save(cartItem);
    }

    @Transactional(readOnly = true)
    @Override
    public List<CartItemResponseDto> getAll() {
        return cartItemRepository.findAll()
                .stream()
                .map(cartItemMapper::toDto)
                .toList();
    }

    @Transactional
    @Override
    public void update(CartItem cartItem) {
        cartItemRepository.save(cartItem);
    }

    @Transactional
    @Override
    public void delete(CartItem cartItem) {
        cartItemRepository.delete(cartItem);
    }
}
