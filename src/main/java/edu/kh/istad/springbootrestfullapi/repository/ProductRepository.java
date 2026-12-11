package edu.kh.istad.springbootrestfullapi.repository;


import edu.kh.istad.springbootrestfullapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Using SQL (uses PostgreSQL table & column names: m1_products, is_available, qty)
    @Query(nativeQuery = true,
            value = """
                SELECT *
                FROM m1_products
                WHERE is_available = ?1 AND qty > ?2
            """
    )
    List<Product> findAvailableProductUsingSQL(Boolean isAvailable, Integer qty);

    // Using JPQL (uses Java class & field names from Product.java)
    @Query(value = """
                SELECT p
                FROM Product p
                WHERE p.isAvailable = :isAvailable AND p.qty > :qty
            """
    )
    List<Product> findAvailableProductUsingJPQL(@Param("isAvailable") Boolean isAvailable,
                                                @Param("qty") Integer qty);
}
