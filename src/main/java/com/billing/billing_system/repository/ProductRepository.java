package com.billing.billing_system.repository;

import com.billing.billing_system.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
@Repository
public class ProductRepository {
    public List<Product> productData = new ArrayList<>() ;
    private final JdbcTemplate jdbcTemplate;

    public ProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

//    public void addProduct(Product product){
//
//        Product p = new Product(product.getName(),product.getPrice(),product.getGstPercentage(),product.getStockQuantity());
//
//        productData.add(p);
//
//    }

    public void addProduct(Product product) {
        String sql = "INSERT INTO product (name, price, gst_percentage, stock_quantity) VALUES (?, ?, ?, ?)";

        jdbcTemplate.update(sql,
                product.getName(),
                product.getPrice(),
                product.getGstPercentage(),
                product.getStockQuantity()
        );
    }

    public List<Product> getAllProduct(){
        return productData;
    }

    public Product updateById(String id, Product product){
         for(int i=0;i<productData.size();i++){
             if(productData.get(i).getId().equals(id)){
                 Product p = productData.get(i);
                 p.setPrice(product.getPrice());
                 p.setStockQuantity(product.getStockQuantity());
                 productData.set(i,p);
                 return  p;
             }
         }
         return null;
    }

    public boolean deleteById(String id){
        for(int i=0;i<productData.size();i++){
            if(productData.get(i).getId().equals(id)){
                 productData.remove(i);
                return  true;
            }
        }
        return false;
    }

    public Product getProductById(String id){
        for(int i=0;i<productData.size();i++){
            if(productData.get(i).getId().equals(id)){
                return  productData.get(i);
            }
        }
        return null;
    }



}
