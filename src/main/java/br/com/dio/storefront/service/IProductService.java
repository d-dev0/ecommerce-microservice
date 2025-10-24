package br.com.dio.storefront.service;

import br.com.dio.storefront.dto.ProductDTO;
import java.util.List;

public interface IProductService {
    ProductDTO create(ProductDTO dto);
    ProductDTO update(Long id, ProductDTO dto);
    ProductDTO getById(Long id);
    List<ProductDTO> listAll();
    void delete(Long id);
    void changeActivated(Long id, Boolean active);
}
