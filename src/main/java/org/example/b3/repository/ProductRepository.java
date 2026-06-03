package org.example.b3.repository;




import org.example.b3.entity.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Product findBySku(String sku);

    List<Product> findByQuantityLessThan(Long quantity);

    @Modifying
    @Query("""
            update Product p
            set p.quantity = p.quantity - :quantity
            where p.sku = :sku
            """)
    int exportProduct(
            @Param("sku") String sku,
            @Param("quantity") Long quantity
    );

    @Modifying
    @Query("""
            update Product p
            set p.quantity = p.quantity + :quantity
            where p.sku = :sku
            """)
    int importProduct(
            @Param("sku") String sku,
            @Param("quantity") Long quantity
    );
}
