package javaWeb.ss15.controller;

import jakarta.validation.Valid;
import javaWeb.ss15.dto.product.ProductDTO;
import javaWeb.ss15.dto.response.ApiResponse;
import javaWeb.ss15.dto.response.JwtResponse;
import javaWeb.ss15.dto.response.PageResponse;
import javaWeb.ss15.dto.user.LoginDTO;
import javaWeb.ss15.dto.user.RegisterDTO;
import javaWeb.ss15.dto.user.UserResponse;
import javaWeb.ss15.entity.Product;
import javaWeb.ss15.mapper.ProductMapper;
import javaWeb.ss15.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@EnableMethodSecurity
public class ProductController {

    private final IProductService productService;
    private final ProductMapper productMapper;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<ProductDTO>>> getAll(Pageable pagable) {
        Page<Product> page = productService.getPageProducts(pagable);
        PageResponse<ProductDTO> response = new PageResponse<>(
                page.map(productMapper::toResponseDTO).getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );

        return ResponseEntity.ok(ApiResponse.success(200,
                response
        ));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('STAFF')")
    public ResponseEntity<ApiResponse<ProductDTO>> createProduct(@RequestBody @Valid ProductDTO dto) {
        return ResponseEntity.ok(ApiResponse.success(201,
                productMapper.toResponseDTO(productService.createProduct(dto))
        ));
    }

    @PutMapping("/{productId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('STAFF')")
    public ResponseEntity<ApiResponse<ProductDTO>> updateProduct(
            @PathVariable Long productId,
            @RequestBody @Valid ProductDTO dto
    ) {
        return ResponseEntity.ok(ApiResponse.success(201,
                productMapper.toResponseDTO(productService.updateProduct(productId,dto))
        ));
    }

    @DeleteMapping("/{productId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('STAFF')")
    public ResponseEntity<ApiResponse<ProductDTO>> deleteProduct(
            @PathVariable Long productId
    ) {
        productService.deleteProduct(productId);
        return ResponseEntity.ok(ApiResponse.success(201,
                null,
                "Xoá sản phẩm thành công"
        ));
    }
}
