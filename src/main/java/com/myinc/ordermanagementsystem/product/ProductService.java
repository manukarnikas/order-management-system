package com.myinc.ordermanagementsystem.product;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product create(Product product){
        return this.productRepository.save(product);
    }

    public Product getById(Long id){
        return this.productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> getAll(){

        return this.productRepository.findAll();
    }

    public Product update(Long id,Product updatedProduct){
        Product existing = getById(id);
        existing.setName(updatedProduct.getName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setPrice(updatedProduct.getPrice());
        existing.setStock(updatedProduct.getStock());
        return this.productRepository.save(existing);
    }

    public void delete(long id){
        this.productRepository.deleteById(id);
    }
}
