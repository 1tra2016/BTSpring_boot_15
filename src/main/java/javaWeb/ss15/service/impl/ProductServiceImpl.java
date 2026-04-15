package javaWeb.ss15.service.impl;

import javaWeb.ss15.dto.product.ProductDTO;
import javaWeb.ss15.entity.Product;
import javaWeb.ss15.exception.exceptions.ResourceNotFoundException;
import javaWeb.ss15.mapper.ProductMapper;
import javaWeb.ss15.repository.ProductRepository;
import javaWeb.ss15.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {
    private final ProductRepository productRepo;
    private final ProductMapper  productMapper;


    @Override
    public Page<Product> getPageProducts(Pageable pagable) {
        Page<Product> pages =  productRepo.findAll(pagable);
        return pages;
    }

    @Override
    public Product createProduct(ProductDTO dto) {
        return productRepo.save(productMapper.toEntity(dto));
    }

    @Override
    public Product updateProduct(Long id, ProductDTO dto) {
        productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Sản phẩm không tồn tại"));
        return productRepo.save(productMapper.toEntity(dto));
    }

    @Override
    public void deleteProduct(Long id) {
        productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Sản phẩm không tồn tại"));
        productRepo.deleteById(id);
    }
}
