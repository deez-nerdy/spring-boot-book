package spring.bookstore.springbootintro.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemRequestDto {
    @NotNull(message = "is required")
    private Long itemId;

    @NotNull(message = "is required")
    @Min(value = 1, message = "can't be zero or negative")
    private int quantity;
}
