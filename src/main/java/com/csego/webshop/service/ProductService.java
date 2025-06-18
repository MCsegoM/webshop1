package com.csego.webshop.service;

import com.csego.webshop.entity.Product;
import com.csego.webshop.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public void saveProduct(Product product) {
        productRepository.save(product);
    }

    // Törlés ID alapján
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Módosítás raktáron lévő mennyiség
    @PostMapping("/api/post")
    public void updateStock(Long id, int newStock) {
        Optional<Product> productOpt = productRepository.findById(id);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            product.setRaktaron(newStock);
            productRepository.save(product);
        }
    }
}

