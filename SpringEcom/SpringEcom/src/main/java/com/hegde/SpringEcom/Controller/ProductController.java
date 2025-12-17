package com.hegde.SpringEcom.Controller;

import com.hegde.SpringEcom.Model.Product;
import com.hegde.SpringEcom.Service.ProductService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
@RestController
@RequestMapping("/api")
@CrossOrigin

public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts() {

        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        System.out.println(id);
        Product product=productService.getProductById(id);
        if (product.getId() > 0) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile) {


        Product product1= null;
        try {
            product1 = productService.addProduct(product, imageFile);
            return new ResponseEntity<>(product1, HttpStatus.CREATED);
        } catch (IOException e) {
            return new  ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }




    }

    @GetMapping("product/{id}/image")
    public ResponseEntity<byte[]> findproductById(@PathVariable int id) {
       Product product =productService.getProductById(id);
       if(product.getId()>0)
       {
           return new ResponseEntity<>(product.getImageData(),HttpStatus.OK);
       }
       else
       {
           return new ResponseEntity<>(HttpStatus.NOT_FOUND);
       }

    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String>updateProduct(@PathVariable int id, @RequestPart Product product, @RequestPart MultipartFile imageFile )
    {

          Product productupdated=null;
        try {
            productupdated=productService.addProduct(product,imageFile);
            return new ResponseEntity<>("Updated the product",HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String>deleteProductById(@PathVariable int id)
   {
        Product product2=productService.getProductById(id);

        if(product2.getId()>0)
        {
            return new ResponseEntity<>("Product is Deleted",HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

//        if(product.getId()>0)
//        {
//
//            return new ResponseEntity<>("Product is Deleted",HttpStatus.OK);
//        }
//        else
//        {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
    }

    @GetMapping("products/search")
    public ResponseEntity<List<Product>>SearchProduct(@RequestParam String keyword)
    {
//        List<Product>product=productService.searchproduct(keyword);
        System.out.println("The Search word is "+keyword);
        return new ResponseEntity<>(productService.searchproduct(keyword),HttpStatus.OK);

    }




}



