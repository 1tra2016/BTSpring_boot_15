package javaWeb.ss15.mapper;

import javaWeb.ss15.dto.product.ProductDTO;
import javaWeb.ss15.entity.Product;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductDTO toResponseDTO(Product product);
    Product toEntity(ProductDTO dto);
}
