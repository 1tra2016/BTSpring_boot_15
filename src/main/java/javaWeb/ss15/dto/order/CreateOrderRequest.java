package javaWeb.ss15.dto.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import javaWeb.ss15.dto.orderItem.OrderItemRequest;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateOrderRequest {

    @NotEmpty(message = "Danh sách sản phẩm không được rỗng")
    @Valid
    private List<OrderItemRequest> items;
}