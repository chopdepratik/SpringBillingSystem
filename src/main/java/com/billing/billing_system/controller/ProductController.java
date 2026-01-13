package com.billing.billing_system.controller;

import com.billing.billing_system.model.Product;
import com.billing.billing_system.service.ProductServiceImplement;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    private ProductServiceImplement productServiceImplement;
    public ProductController(ProductServiceImplement productServiceImplement){
        this.productServiceImplement=productServiceImplement;
    }

    @PostMapping("/add")
    public boolean addProduct(@RequestBody Product product){
        try{
            return  productServiceImplement.addProduct(product);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/get-all-product")
    public List<Product> getAllProduct(){
        try{
            return  productServiceImplement.getAllProduct();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PutMapping("/update-by-id/{id}")
    public Product updateById(@PathVariable String id,@RequestBody Product product){
        System.out.println("product from controller"+ product);
        try{
            return  productServiceImplement.updateById(id,product);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DeleteMapping("/delete-by-id/{id}")
    public boolean deleteById(@PathVariable String id){

        try{
            return  productServiceImplement.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
