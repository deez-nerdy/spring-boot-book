package spring.bookstore.springbootintro.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import spring.bookstore.springbootintro.dto.request.CartItemRequestDto;
import spring.bookstore.springbootintro.dto.request.CartItemUpdateRequestDto;
import spring.bookstore.springbootintro.dto.response.ShoppingCartResponseDto;
import spring.bookstore.springbootintro.service.shopping.cart.ShoppingCartService;

@Tag(
        name = "Shopping cart management",
        description = "Endpoints for managing shopping cart and cart items"
)
@RequiredArgsConstructor
@RestController
@RequestMapping("/cart")
public class ShoppingCartController {
    private final ShoppingCartService shoppingCartService;

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(
            summary = "Get cart",
            description = "Get user shopping cart"
    )
    public ShoppingCartResponseDto getCart(Authentication authentication) {
        return shoppingCartService.get(authentication.getName());
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(
            summary = "Add item to cart",
            description = "Add item to cart by book id"
    )
    public ShoppingCartResponseDto addBook(
            @RequestBody @Valid CartItemRequestDto cartItemDto,
                        Authentication authentication
    ) {
        String email = authentication.getName();
        return shoppingCartService.addBook(cartItemDto, email);
    }

    @PutMapping("/items/{cartItemId}")
    @PreAuthorize("hasRole('USER')")
    @ResponseStatus(HttpStatus.OK)
    @Operation(
            summary = "Update item quantity",
            description = "Update shopping cart item quantity by item id"
    )
    public ShoppingCartResponseDto update(
            @PathVariable("cartItemId") @NotNull(message = "is required") Long itemId,
            @RequestBody CartItemUpdateRequestDto requestDto,
            Authentication authentication
    ) {
        String email = authentication.getName();
        return shoppingCartService.update(itemId, requestDto, email);
    }

    @DeleteMapping("/items/{cartItemId}")
    @PreAuthorize("hasRole('USER')")
    @ResponseStatus(HttpStatus.OK)
    @Operation(
            summary = "Remove item from cart",
            description = "Remove item from shopping cart by item id"
    )
    public void deleteBook(@PathVariable("cartItemId")
                               @NotNull(message = "is required") Long itemId,
                           Authentication authentication) {
        String email = authentication.getName();
        shoppingCartService.delete(itemId, email);
    }
}
