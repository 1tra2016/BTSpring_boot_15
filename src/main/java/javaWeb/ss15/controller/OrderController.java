package javaWeb.ss15.controller;

import jakarta.validation.Valid;
import javaWeb.ss15.dto.order.CreateOrderRequest;
import javaWeb.ss15.dto.order.OrderResponse;
import javaWeb.ss15.dto.product.ProductDTO;
import javaWeb.ss15.dto.response.ApiResponse;
import javaWeb.ss15.dto.response.PageResponse;
import javaWeb.ss15.entity.enums.OrderStatus;
import javaWeb.ss15.mapper.OrderMapper;
import javaWeb.ss15.service.IOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static javaWeb.ss15.helper.SecurityHelper.getCurrentUser;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@EnableMethodSecurity
public class OrderController {

    private final IOrderService orderService;
    private final OrderMapper orderMapper ;

    // 🟢 CUSTOMER đặt hàng
    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<OrderResponse>> create(
            @RequestBody @Valid CreateOrderRequest request
    ) {
        OrderResponse response = orderMapper.toDTO(orderService.createOrder(request.getItems()));
        return ResponseEntity.ok(ApiResponse.success(200,
                response
        ));
    }

    @GetMapping("/my-orders")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> myOrders() {
        List<OrderResponse> response = orderService.getMyListOrders()
                .stream()
                .map(orderMapper::toDTO)
                .toList();
        return ResponseEntity.ok(ApiResponse.success(200,
                response
        ));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('STAFF','ADMIN')")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(ApiResponse.success(200,
                orderService.getAll()
        ));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<?> updateStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status
    ) {
        return ResponseEntity.ok(ApiResponse.success(200,
                orderService.updateStatus(id, status)
        ));
    }
}