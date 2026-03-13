package com.gcu.cloudapp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        logger.info("Entering getAllProducts()");
        List<Product> products = productRepository.findAll();
        logger.info("Exiting getAllProducts() - found {} products", products.size());
        return products;
    }

    public Optional<Product> getProductById(int id) {
        logger.info("Entering getProductById() - id: {}", id);
        Optional<Product> product = productRepository.findById(id);
        logger.info("Exiting getProductById()");
        return product;
    }

    public void saveProduct(Product product) {
        logger.info("Entering saveProduct() - product: {}", product.getName());
        productRepository.save(product);
        logger.info("Exiting saveProduct()");
    }

    public void deleteProduct(int id) {
        logger.info("Entering deleteProduct() - id: {}", id);
        productRepository.deleteById(id);
        logger.info("Exiting deleteProduct()");
    }
}
