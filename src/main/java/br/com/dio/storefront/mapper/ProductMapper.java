package br.com.dio.storefront.mapper;

import br.com.dio.storefront.entity.Product;
import br.com.dio.storefront.dto.ProductDTO;

public class ProductMapper {

    public static ProductDTO toDto(Product p) {
        if (p == null) return null;
        ProductDTO dto = new ProductDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setDescription(p.getDescription());
        dto.setPrice(p.getPrice());
        dto.setActive(p.getActive());
        return dto;
    }

    public static Product toEntity(ProductDTO dto) {
        if (dto == null) return null;
        Product p = new Product();
        p.setId(dto.getId());
        p.setName(dto.getName());
        p.setDescription(dto.getDescription());
        p.setPrice(dto.getPrice());
        p.setActive(dto.getActive() == null ? Boolean.TRUE : dto.getActive());
        return p;
    }
}
