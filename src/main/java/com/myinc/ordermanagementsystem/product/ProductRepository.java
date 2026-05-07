package com.myinc.ordermanagementsystem.product;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Long> {

    /**   -- Atomic Update: used here for concurrency protection. Different from atomicity (all or nothing) which @transactional provides --    **/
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


    /** --- pessimistic locking -- **/
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM Product p WHERE p.id = :id")
    Optional<Product> findByIdPessimisticLocking(Long id);        // Pessimistic locking locks at read time
    /** -- end pessimistic locking -- **/

}
