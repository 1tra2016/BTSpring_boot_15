package javaWeb.ss15.service;

import javaWeb.ss15.dto.orderItem.OrderItemRequest;
import javaWeb.ss15.entity.Order;
import javaWeb.ss15.entity.User;
import javaWeb.ss15.entity.enums.OrderStatus;

import java.util.List;

public interface IOrderService {
    Order createOrder(List<OrderItemRequest> itemsRequest);
    List<Order> getMyListOrders();
    List<Order> getAll();
    Order updateStatus(Long orderId, OrderStatus orderStatus);
}
