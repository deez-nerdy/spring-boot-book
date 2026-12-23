package spring.bookstore.springbootintro.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import spring.bookstore.springbootintro.model.Status;

@Getter
@Setter
public class OrderStatusPatchRequestDto {
    @NotNull(message = "is required")
    private Status status;
}
