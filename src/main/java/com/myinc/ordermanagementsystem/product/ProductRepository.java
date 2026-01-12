package com.myinc.ordermanagementsystem.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product,Long> {

    /**   -- Atomic Update  --    **/
    @Modifying
    @Query("""
    UPDATE Product p
    SET p.stock = p.stock - :quantity
    WHERE p.id = :productId
      AND p.stock >= :quantity
""")
    int decrementStockIfAvailable(
            @Param("productId") Long productId,
            @Param("quantity") int quantity
    );
    /**    -- End Atomic Update --    **/



}
