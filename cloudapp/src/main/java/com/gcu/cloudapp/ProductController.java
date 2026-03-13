package com.gcu.cloudapp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@Controller
@RequestMapping("/products")
public class ProductController {

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    @Autowired
    private ProductService productService;

    @GetMapping
    public String getAllProducts(Model model) {
        logger.info("Entering getAllProducts()");
        model.addAttribute("products", productService.getAllProducts());
        logger.info("Exiting getAllProducts()");
        return "index";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        logger.info("Entering showAddForm()");
        model.addAttribute("product", new Product());
        logger.info("Exiting showAddForm()");
        return "add-product";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute Product product) {
        logger.info("Entering addProduct()");
        productService.saveProduct(product);
        logger.info("Exiting addProduct()");
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        logger.info("Entering showEditForm() - id: {}", id);
        Optional<Product> product = productService.getProductById(id);
        if (product.isPresent()) {
            model.addAttribute("product", product.get());
        }
        logger.info("Exiting showEditForm()");
        return "edit-product";
    }

    @PostMapping("/edit/{id}")
    public String editProduct(@PathVariable int id, @ModelAttribute Product product) {
        logger.info("Entering editProduct() - id: {}", id);
        product.setId(id);
        productService.saveProduct(product);
        logger.info("Exiting editProduct()");
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) {
        logger.info("Entering deleteProduct() - id: {}", id);
        productService.deleteProduct(id);
        logger.info("Exiting deleteProduct()");
        return "redirect:/products";
    }
}