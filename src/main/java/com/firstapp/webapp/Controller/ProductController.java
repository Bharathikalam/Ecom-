package com.firstapp.webapp.Controller;

import com.firstapp.webapp.Model.Product;
import com.firstapp.webapp.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("api")
class ProductController {
    @Autowired
    ProductService service;

    @GetMapping("products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }

    @GetMapping("product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id) {
        Product product = service.getById(id);
        if (product != null) return new ResponseEntity<>(product, HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile) {
        try {
            Product prod = service.addProduct(product, imageFile);
            return new ResponseEntity<>(prod, HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart Product product, @RequestPart MultipartFile imageFile) {
        try {
            Product pord = service.updateProduct(id, product, imageFile);
            if (pord != null) return new ResponseEntity<>("Updated", HttpStatus.ACCEPTED);
            else return new ResponseEntity<>("Product Not Found", HttpStatus.BAD_REQUEST);
        } catch (IOException e) {
            return new ResponseEntity<>("Product Not Found", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("product/{productId}/image")
    public ResponseEntity<byte[]> getImageById(@PathVariable int productId) {
        Product product = service.getById(productId);
        byte[] imageFile = product.getImageData();
        return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).body(imageFile);
    }

    @DeleteMapping("product/{id}")
    public ResponseEntity<String> deleteProductById(@PathVariable int id) {
        Product pord=service.getById(id);
        if(pord!=null) {
            service.deleteById(id);
            return new ResponseEntity<>("Succesfully Deleted", HttpStatus.OK);
        }
        return new ResponseEntity<>("Product not present",HttpStatus.NOT_FOUND);
    }
    @GetMapping("products/search")
    public ResponseEntity<List<Product>> ProductSearch(@RequestParam String keyword){
       List<Product> products=service.searchProduct(keyword);
       return new ResponseEntity<>(products,HttpStatus.OK);
    }

}


