package com.bt.bt1ss15;

import org.springframework.stereotype.Repository;

//phan 1 boi vi pricelessthan là sẽ kiếm nhỏ hơn maxPrice và thiếu greaterthan để in ra stock =0
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category, Double maxPrice, Integer quantity
    );
}
