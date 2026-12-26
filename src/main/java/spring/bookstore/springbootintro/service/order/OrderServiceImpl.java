package spring.bookstore.springbootintro.service.order;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.bookstore.springbootintro.dto.request.OrderCreateRequestDto;
import spring.bookstore.springbootintro.dto.request.OrderStatusPatchRequestDto;
import spring.bookstore.springbootintro.dto.response.CreateOrderResponseDto;
import spring.bookstore.springbootintro.dto.response.OrderItemResponseDto;
import spring.bookstore.springbootintro.dto.response.OrderResponseDto;
import spring.bookstore.springbootintro.exception.EntityNotFoundException;
import spring.bookstore.springbootintro.mapper.OrderItemMapper;
import spring.bookstore.springbootintro.mapper.OrderMapper;
import spring.bookstore.springbootintro.model.Order;
import spring.bookstore.springbootintro.model.OrderItem;
import spring.bookstore.springbootintro.model.ShoppingCart;
import spring.bookstore.springbootintro.model.Status;
import spring.bookstore.springbootintro.model.User;
import spring.bookstore.springbootintro.repository.order.OrderRepository;
import spring.bookstore.springbootintro.repository.order.item.OrderItemRepository;
import spring.bookstore.springbootintro.repository.shopping.cart.ShoppingCartRepository;
import spring.bookstore.springbootintro.repository.user.UserRepository;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ShoppingCartRepository shoppingCartRepository;
    private final UserRepository userRepository;
    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;

    @Transactional
    @Override
    public CreateOrderResponseDto save(OrderCreateRequestDto requestDto, String email) {
        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(
                                () -> new EntityNotFoundException(
                                        "Can't find user with email: " + email
                                )
                        );
        ShoppingCart shopCart = shoppingCartRepository.findByUserId(user.getId());

        Order order = cartToOrder(shopCart, user, requestDto.getShippingAddress());
        order.setTotal(order.getOrderItems()
                .stream()
                .map(orderItem
                        -> orderItem.getPrice().multiply(
                                BigDecimal.valueOf(orderItem.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add));

        orderRepository.save(order);
        return orderMapper.toCreateOrderResponseDto(order);
    }

    @Transactional(readOnly = true)
    @Override
    public List<OrderResponseDto> getAll(String email) {
        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(
                                () -> new EntityNotFoundException(
                                        "Can't find user with email: " + email
                                )
                        );
        return orderRepository.findAllByUserId(user.getId())
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }

    @Transactional
    @Override
    public OrderResponseDto patch(Long orderId, OrderStatusPatchRequestDto patchDto) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(
                        () -> new EntityNotFoundException("Can't find order with id: " + orderId)
        );

        order.setStatus(patchDto.getStatus());
        return orderMapper.toDto(order);
    }

    @Transactional(readOnly = true)
    @Override
    public List<OrderItemResponseDto> getAllItems(Long orderId, String email) {
        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(
                                () -> new EntityNotFoundException(
                                        "Can't find user with email: " + email
                                )
                        );
        Order order = orderRepository.findByIdAndUserId(orderId, user.getId());

        return order.getOrderItems()
                .stream()
                .map(orderItemMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public OrderItemResponseDto getItemById(Long orderId, Long itemId, String email) {
        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(
                                () -> new EntityNotFoundException(
                                        "Can't find user with email: " + email
                                )
                        );

        OrderItem item =
                orderItemRepository
                        .findByIdAndOrderIdAndOrderUserId(itemId, orderId, user.getId())
                        .orElseThrow(
                                () -> new EntityNotFoundException(
                                        "Can't find item with id: " + itemId
                                                + "in order with id: " + orderId
                                )
                        );
        return orderItemMapper.toDto(item);
    }

    private Order cartToOrder(
            ShoppingCart shoppingCart, User user, String shippingAddress) {
        Order order = orderMapper.toOrderFromShoppingCart(shoppingCart);
        order.getOrderItems().forEach(orderItem -> orderItem.setOrder(order));
        order.setUser(user);
        order.setStatus(Status.CREATED);
        order.setOrderDate(LocalDateTime.now());
        order.setShippingAddress(shippingAddress);
        return order;
    }
}
