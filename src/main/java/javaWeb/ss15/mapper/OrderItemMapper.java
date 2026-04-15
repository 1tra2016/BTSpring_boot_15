package javaWeb.ss15.mapper;

import javaWeb.ss15.dto.orderItem.OrderItemDTO;
import javaWeb.ss15.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    OrderItemDTO toDTO(OrderItem entity);
}