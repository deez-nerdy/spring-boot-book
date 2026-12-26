package spring.bookstore.springbootintro.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring.bookstore.springbootintro.dto.request.OrderCreateRequestDto;
import spring.bookstore.springbootintro.dto.request.OrderStatusPatchRequestDto;
import spring.bookstore.springbootintro.dto.response.CreateOrderResponseDto;
import spring.bookstore.springbootintro.dto.response.OrderItemResponseDto;
import spring.bookstore.springbootintro.dto.response.OrderResponseDto;
import spring.bookstore.springbootintro.service.order.OrderService;

@Tag(
        name = "Order management",
        description = "Endpoints for managing orders and order items"
)
@RequiredArgsConstructor
@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(
            summary = "Create order",
            description = "Create order from shopping cart items"
    )
    public CreateOrderResponseDto save(
            @RequestBody @Valid OrderCreateRequestDto requestDto,
            Authentication authentication
    ) {
        String email = authentication.getName();
        return orderService.save(requestDto, email);
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(
            summary = "Get order history",
            description = "Get list of all orders"
    )
    public List<OrderResponseDto> getAll(
            Authentication authentication
    ) {
        String email = authentication.getName();
        return orderService.getAll(email);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(
            summary = "Update order status",
            description = "Update exist order status to status from input"
    )
    public OrderResponseDto updateOrderStatus(
            @PathVariable Long id,
            @RequestBody @Valid OrderStatusPatchRequestDto patchDto
    ) {
        return orderService.patch(id, patchDto);
    }

    @GetMapping("/{orderId}/items")
    @PreAuthorize("hasRole('USER')")
    @Operation(
            summary = "Get item list",
            description = "Get list of all items from one order by id"
    )
    public List<OrderItemResponseDto> getAllItems(
            @PathVariable Long orderId,
            Authentication authentication
    ) {
        String email = authentication.getName();
        return orderService.getAllItems(orderId, email);
    }

    @GetMapping("/{orderId}/items/{itemId}")
    @PreAuthorize("hasRole('USER')")
    @Operation(
            summary = "Get item by id",
            description = "Get item from specific order by order id and item id"
    )
    public OrderItemResponseDto getItemById(
            @PathVariable Long orderId,
            @PathVariable Long itemId,
            Authentication authentication
    ) {
        String email = authentication.getName();
        return orderService.getItemById(orderId, itemId, email);
    }
}
