package javaWeb.ss15.mapper;

import javaWeb.ss15.dto.order.OrderResponse;
import javaWeb.ss15.dto.orderItem.OrderItemDTO;
import javaWeb.ss15.entity.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponse toDTO(Order order);
}