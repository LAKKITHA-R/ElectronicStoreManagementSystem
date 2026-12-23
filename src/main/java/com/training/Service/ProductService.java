package com.training.Service;

import com.training.Entity.Product;
import com.training.Entity.Supplier;
import com.training.Repository.ProductRepository;
import com.training.Repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    // CREATE
    public Product addProduct(Product product) {

        if (product.getSupplier() == null ||
                product.getSupplier().getSupplierId() == null) {
            throw new RuntimeException("Supplier ID is required");
        }

        Long supplierId = product.getSupplier().getSupplierId();

        Supplier supplier = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        product.setSupplier(supplier);

        return productRepository.save(product);
    }

    // READ
    public Product getProduct(Long id) {

        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // UPDATE
    public Product updateProduct(Long id, Product newProduct) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setProductName(newProduct.getProductName());
        product.setCategory(newProduct.getCategory());
        product.setPrice(newProduct.getPrice());
        product.setStockQuantity(newProduct.getStockQuantity());

        if (newProduct.getSupplier() != null &&
                newProduct.getSupplier().getSupplierId() != null) {

            Long supplierId = newProduct.getSupplier().getSupplierId();

            Supplier supplier = supplierRepository.findById(supplierId)
                    .orElseThrow(() -> new RuntimeException("Supplier not found"));

            product.setSupplier(supplier);
        }

        return productRepository.save(product);
    }

    // DELETE
    public void deleteProduct(Long id) {

        productRepository.deleteById(id);
    }

    // CONDITIONAL SELECT
    public List<Product> getLowStockLaptops() {

        return productRepository.findLowStockLaptops();
    }
}