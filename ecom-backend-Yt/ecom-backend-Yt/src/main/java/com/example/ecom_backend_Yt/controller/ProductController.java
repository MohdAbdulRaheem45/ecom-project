package com.example.ecom_backend_Yt.controller;


import com.example.ecom_backend_Yt.model.Product;
import com.example.ecom_backend_Yt.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.service.annotation.GetExchange;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
     private ProductService service;
    @GetMapping("/products")
     public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(service.getAllProduts(),HttpStatus.OK);
     }
     @GetMapping("product/{id}")
     public  ResponseEntity<Product> getProductById(@PathVariable int id){
        Product p=service.getProdcutById(id);
        if(p!=null){
            return new ResponseEntity<>(p,HttpStatus.OK);
        }else{
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
     }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(
            @RequestPart("product") String productJson,
            @RequestPart("imageFile") MultipartFile imageFile) {

        try {
            ObjectMapper mapper = new ObjectMapper();
            Product product = mapper.readValue(productJson, Product.class);

            Product saved = service.addProduct(product, imageFile);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);

        } catch (Exception e) {
            e.printStackTrace(); // IMPORTANT for debugging
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

     @GetMapping("/product/{productid}/image")
    public  ResponseEntity<byte[]> getimage(@PathVariable int productid){
        Product p=service.getProdcutById(productid);
        byte[] imageFile=p.getImageData();
        return ResponseEntity.ok().contentType(MediaType.valueOf(p.getImageType())).body(imageFile);
     }
}