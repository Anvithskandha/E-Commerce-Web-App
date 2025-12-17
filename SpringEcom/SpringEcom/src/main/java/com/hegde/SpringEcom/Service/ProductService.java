package com.hegde.SpringEcom.Service;

import com.hegde.SpringEcom.Model.Product;
import com.hegde.SpringEcom.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@Service
public class ProductService {


    @Autowired
    ProductRepo repo;


    public List<Product> getAllProducts() {

        return repo.findAll();
    }

    public Product getProductById(int id) {

       return repo.findById(id).orElse(new Product(-1));


    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return repo.save(product);

    }

    public void deleteproductById(int id) {


        repo.deleteById(id);


    }

    public List<Product> searchproduct(String keyword)
    {
        return repo.searchProduct(keyword);
    }
}


