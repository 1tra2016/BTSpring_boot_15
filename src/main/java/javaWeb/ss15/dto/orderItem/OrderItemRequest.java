package javaWeb.ss15.dto.orderItem;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemRequest {

    @NotNull(message = "ProductId không được null")
    private Long productId;

    @NotNull(message = "Quantity không được null")
    @Min(value = 1, message = "Quantity phải >= 1")
    private Integer quantity;
}