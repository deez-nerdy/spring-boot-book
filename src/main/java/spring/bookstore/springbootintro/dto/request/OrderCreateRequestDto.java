package spring.bookstore.springbootintro.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderCreateRequestDto {
    @NotBlank(message = "is required")
    private String shippingAddress;
}
