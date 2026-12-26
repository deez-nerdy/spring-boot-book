package spring.bookstore.springbootintro.service.shopping.cart;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.bookstore.springbootintro.dto.request.CartItemRequestDto;
import spring.bookstore.springbootintro.dto.request.CartItemUpdateRequestDto;
import spring.bookstore.springbootintro.dto.response.ShoppingCartResponseDto;
import spring.bookstore.springbootintro.exception.EntityNotFoundException;
import spring.bookstore.springbootintro.mapper.ShoppingCartMapper;
import spring.bookstore.springbootintro.model.Book;
import spring.bookstore.springbootintro.model.CartItem;
import spring.bookstore.springbootintro.model.ShoppingCart;
import spring.bookstore.springbootintro.model.User;
import spring.bookstore.springbootintro.repository.book.BookRepository;
import spring.bookstore.springbootintro.repository.shopping.cart.ShoppingCartRepository;
import spring.bookstore.springbootintro.repository.shopping.cart.item.CartItemRepository;
import spring.bookstore.springbootintro.repository.user.UserRepository;

@Service
@RequiredArgsConstructor
public class ShoppingCartServiceImpl implements ShoppingCartService {
    private final ShoppingCartRepository shoppingCartRepository;
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;
    private final BookRepository bookRepository;
    private final ShoppingCartMapper shoppingCartMapper;

    @Override
    public void bindToUser(User user) {
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.setUser(user);

        shoppingCartRepository.save(shoppingCart);
    }

    @Transactional(readOnly = true)
    @Override
    public ShoppingCartResponseDto get(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(
                        () -> new EntityNotFoundException("Can't find user with email: " + email)
                );
        ShoppingCart shopCart = shoppingCartRepository.findByUserId(user.getId());
        return shoppingCartMapper.toDto(shopCart);
    }

    @Transactional
    @Override
    public ShoppingCartResponseDto addBook(CartItemRequestDto cartItemDto, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(
                        () -> new EntityNotFoundException("Can't find user with email: " + email)
                );
        ShoppingCart shopCart = shoppingCartRepository.findByUserId(user.getId());

        Book book = bookRepository.findById(cartItemDto.getItemId())
                .orElseThrow(
                        () -> new EntityNotFoundException("Can't find book with id: "
                                + cartItemDto.getItemId())
                );

        CartItem cartItem = cartItemBuilder(shopCart, book, cartItemDto.getQuantity());

        shopCart.getItems()
                .stream()
                .filter(b -> b.getBook().getId().equals(cartItem.getBook().getId()))
                .findFirst()
                .ifPresentOrElse(b -> b.setQuantity(b.getQuantity() + cartItemDto.getQuantity()),
                        () -> {
                            shopCart.getItems().add(cartItem);
                            cartItemRepository.save(cartItem);
                        }
                );
        return shoppingCartMapper.toDto(shopCart);
    }

    @Transactional
    @Override
    public ShoppingCartResponseDto update(
            Long itemId,
            CartItemUpdateRequestDto requestDto,
            String email
    ) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(
                        () -> new EntityNotFoundException("Can't find user with email: " + email)
                );
        ShoppingCart shopCart = shoppingCartRepository.findByUserId(user.getId());

        cartItemRepository.findByIdAndShoppingCartId(itemId, shopCart.getId())
                .stream()
                .findFirst()
                .ifPresentOrElse(item -> item.setQuantity(requestDto.getNewQuantity()),
                        () -> {
                            throw new EntityNotFoundException("There is no such item with id: "
                            + itemId + " in shopping cart");
                        }
                );
        return shoppingCartMapper.toDto(shopCart);
    }

    @Transactional
    @Override
    public void delete(Long itemId, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(
                        () -> new EntityNotFoundException("Can't find user with email: " + email)
                );
        ShoppingCart shopCart = shoppingCartRepository.findByUserId(user.getId());

        CartItem itemToDelete = cartItemRepository.findById(itemId)
                .orElseThrow(
                        () -> new EntityNotFoundException("Can't find item with id: " + itemId)
                );

        cartItemRepository.findByIdAndShoppingCartId(itemId, shopCart.getId())
                .stream()
                .findFirst()
                .ifPresentOrElse(item -> {
                    cartItemRepository.deleteById(itemToDelete.getId());
                    shopCart.getItems().remove(itemToDelete);
                },
                        () -> {
                            throw new EntityNotFoundException("There is no such item with id: "
                                    + itemId + " in shopping cart");
                        }
                );
    }

    private CartItem cartItemBuilder(ShoppingCart shoppingCart, Book book, int quantity) {
        CartItem cartItem = new CartItem();
        cartItem.setShoppingCart(shoppingCart);
        cartItem.setBook(book);
        cartItem.setQuantity(quantity);
        return cartItem;
    }
}
