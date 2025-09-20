package thanh.service;


import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import thanh.repository.ProductRepository;
import thanh.entity.ProductEntity;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<ProductEntity> findAll() {
        return productRepository.findAll();
    }

    public ProductEntity save(ProductEntity p) {
        return productRepository.save(p);
    }

    public Optional<ProductEntity> findById(Long id) {
        return productRepository.findById(id);
    }

    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
}