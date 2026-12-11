package edu.kh.istad.springbootrestfullapi.repository;

import edu.kh.istad.springbootrestfullapi.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testFindAvailableProductUsingSQL(){
        List<Product> productList = productRepository.findAvailableProductUsingSQL(true, 0);
        productList.forEach(product -> {
            System.out.println("Found Product: "+ product.getCode() + " - "+ product.getName());
            System.out.println("-------------------------------------------------");
        });
    }

    @Test
    void testFindAvailableProductUsingJPQL(){
        List<Product> productList = productRepository.findAvailableProductUsingJPQL(true, 0);
        productList.forEach(product -> {
            System.out.println("Found Product: "+ product.getCode() + " - "+ product.getName());
            System.out.println("-------------------------------------------------");
        });
    }

}