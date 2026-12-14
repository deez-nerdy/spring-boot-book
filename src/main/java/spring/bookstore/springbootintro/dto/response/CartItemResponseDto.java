package spring.bookstore.springbootintro.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemResponseDto {
    private Long itemId;
    private Long bookId;
    private String bookTitle;
    private int quantity;
}
