package spring.bookstore.springbootintro.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemRequestDto {
    @NotNull(message = "is required")
    @Positive
    private Long itemId;

    @Positive
    private int quantity;
}
