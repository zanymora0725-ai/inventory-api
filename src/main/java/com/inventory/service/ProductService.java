package com.inventory.service;

import com.inventory.dto.ProductRequestDTO;
import com.inventory.dto.ProductResponseDTO;
import com.inventory.entity.Product;
import com.inventory.repository.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class ProductService {

    private static final Logger LOG =
            Logger.getLogger(ProductService.class);

    @Inject
    ProductRepository repository;

    public List<ProductResponseDTO> getAll() {

        LOG.info("Obteniendo todos los productos");

        return repository.listAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ProductResponseDTO getById(Long id) {

        Product product = repository.findById(id);

        if (product == null) {
            return null;
        }

        return toResponse(product);
    }

    @Transactional
    public ProductResponseDTO create(ProductRequestDTO dto) {

        Product product = new Product();

        product.name = dto.name;
        product.description = dto.description;
        product.price = dto.price;
        product.stock = dto.stock;

        repository.persist(product);

        return toResponse(product);
    }

    @Transactional
    public ProductResponseDTO update(Long id, ProductRequestDTO dto) {

        Product product = repository.findById(id);

        if (product == null) {
            return null;
        }

        product.name = dto.name;
        product.description = dto.description;
        product.price = dto.price;
        product.stock = dto.stock;

        return toResponse(product);
    }

    @Transactional
    public boolean delete(Long id) {

        Product product = repository.findById(id);

        if (product == null) {
            return false;
        }

        repository.delete(product);

        return true;
    }

    private ProductResponseDTO toResponse(Product product) {

        ProductResponseDTO dto =
                new ProductResponseDTO();

        dto.id = product.id;
        dto.name = product.name;
        dto.description = product.description;
        dto.price = product.price;
        dto.stock = product.stock;

        return dto;
    }
}