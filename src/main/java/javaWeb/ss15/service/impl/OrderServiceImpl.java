package javaWeb.ss15.service.impl;

import javaWeb.ss15.dto.orderItem.OrderItemRequest;
import javaWeb.ss15.entity.Order;
import javaWeb.ss15.entity.OrderItem;
import javaWeb.ss15.entity.Product;
import javaWeb.ss15.entity.User;
import javaWeb.ss15.entity.enums.OrderStatus;
import javaWeb.ss15.exception.exceptions.ResourceNotFoundException;
import javaWeb.ss15.repository.OrderRepository;
import javaWeb.ss15.repository.ProductRepository;
import javaWeb.ss15.repository.UserRepository;
import javaWeb.ss15.service.IOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static javaWeb.ss15.helper.SecurityHelper.getCurrentUser;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements IOrderService {
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    @Override
    public Order createOrder(List<OrderItemRequest> itemsRequest) {
        User user = userRepository.findByEmail(getCurrentUser().getUsername())
                .orElseThrow(()->new ResourceNotFoundException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setCreatedDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);

        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest req : itemsRequest) {
            Product product = productRepository.findById(req.getProductId())
                    .orElseThrow();

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(req.getQuantity());
            item.setPriceBuy(product.getPrice());

            total = total.add(
                    product.getPrice().multiply(BigDecimal.valueOf(req.getQuantity()))
            );

            items.add(item);
        }

        order.setItems(items);
        order.setTotalMoney(total);

        return orderRepository.save(order);
    }

    @Override
    public List<Order> getMyListOrders(){
        User user = userRepository.findByEmail(getCurrentUser().getUsername())
                .orElseThrow(()->new ResourceNotFoundException("User not found"));
        return orderRepository.findByUser(user);
    }

    @Override
    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    @Override
    public Order updateStatus(Long orderId, OrderStatus orderStatus) {
        Order order = orderRepository.findById(orderId).orElseThrow(()->new ResourceNotFoundException("Order not found"));
        order.setStatus(orderStatus);
        return orderRepository.save(order);
    }
}
