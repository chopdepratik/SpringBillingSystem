package com.billing.billing_system.service;

import com.billing.billing_system.model.Product;
import com.billing.billing_system.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImplement implements ProductServiceInterface {
    private ProductRepository productRepository;
    public ProductServiceImplement(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    @Override
    public boolean addProduct(Product product) {
        try {
            if (product.getName().length() >= 1 &&
                    product.getGstPercentage()>0&&
                    product.getPrice() >= 1 &&
                    product.getStockQuantity()>= 1

            ) {

                productRepository.addProduct(product);
                return  true;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public Product updateById(String id, Product product) {
        try{

            if(id.length()>0){

                return  productRepository.updateById(id,product);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return product;
    }

    @Override
    public List<Product> getAllProduct() {
        return productRepository.getAllProduct();
    }

    @Override
    public Product addProduct(String id) {
        return null;
    }

    @Override
    public boolean deleteProduct(String id) {
        return false;
    }


}
