package spring.bookstore.springbootintro.service.order;

import java.util.List;
import spring.bookstore.springbootintro.dto.request.OrderCreateRequestDto;
import spring.bookstore.springbootintro.dto.request.OrderStatusPatchRequestDto;
import spring.bookstore.springbootintro.dto.response.CreateOrderResponseDto;
import spring.bookstore.springbootintro.dto.response.OrderItemResponseDto;
import spring.bookstore.springbootintro.dto.response.OrderResponseDto;

public interface OrderService {
    CreateOrderResponseDto save(OrderCreateRequestDto requestDto, String email);

    List<OrderResponseDto> getAll(String email);

    OrderResponseDto patch(Long orderId, OrderStatusPatchRequestDto patchDto);

    List<OrderItemResponseDto> getAllItems(Long orderId, String email);

    OrderItemResponseDto getItemById(Long orderId, Long itemId, String email);
}
