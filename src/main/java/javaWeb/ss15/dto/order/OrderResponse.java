package javaWeb.ss15.dto.order;

import jakarta.persistence.*;
import javaWeb.ss15.entity.OrderItem;
import javaWeb.ss15.entity.User;
import javaWeb.ss15.entity.enums.OrderStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
    private Long id;
    private Long userId;
    private LocalDateTime createdDate;
    private OrderStatus status;
    private BigDecimal totalMoney;
    private List<OrderItem> items;
}
