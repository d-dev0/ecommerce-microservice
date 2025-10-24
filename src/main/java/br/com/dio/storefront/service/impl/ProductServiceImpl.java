package br.com.dio.storefront.service.impl;

import br.com.dio.storefront.dto.ProductDTO;
import br.com.dio.storefront.entity.Product;
import br.com.dio.storefront.mapper.ProductMapper;
import br.com.dio.storefront.repository.ProductRepository;
import br.com.dio.storefront.service.IProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements IProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public ProductDTO create(ProductDTO dto) {
        Product p = ProductMapper.toEntity(dto);
        Product saved = repository.save(p);
        return ProductMapper.toDto(saved);
    }

    @Override
    @Transactional
    public ProductDTO update(Long id, ProductDTO dto) {
        Product existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        if (dto.getActive() != null) existing.setActive(dto.getActive());
        Product saved = repository.save(existing);
        return ProductMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductDTO getById(Long id) {
        return repository.findById(id).map(ProductMapper::toDto).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> listAll() {
        return repository.findAll().stream().map(ProductMapper::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public void changeActivated(Long id, Boolean active) {
        repository.findById(id).ifPresent(p -> {
            p.setActive(active);
            repository.save(p);
        });
    }
}
