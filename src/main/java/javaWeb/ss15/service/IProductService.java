package javaWeb.ss15.service;

import javaWeb.ss15.dto.product.ProductDTO;
import javaWeb.ss15.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IProductService {
    Page<Product> getPageProducts(Pageable pagable);
    Product createProduct(ProductDTO dto);
    Product updateProduct(Long id, ProductDTO dto);
    void deleteProduct(Long id);
}
