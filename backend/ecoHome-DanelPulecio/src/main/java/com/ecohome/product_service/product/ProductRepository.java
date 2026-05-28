package com.ecohome.product_service.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    @Query("""
                SELECT COUNT(p)
                FROM ProductEntity p
                WHERE p.createdBy.id = :userId
            """)
    Long countProductsByUserId(Long userId);
}
