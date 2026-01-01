package com.firstapp.webapp.Repositery;

import com.firstapp.webapp.Model.Product;
import org.hibernate.query.NativeQuery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
    @Query(value = "SELECT * FROM product " +
            "WHERE brand LIKE %:keyword% " +
            "OR category LIKE %:keyword% " +
            "OR description LIKE %:keyword% " +
            "OR name LIKE %:keyword%",
            nativeQuery = true)
    List<Product> searchProduct(String keyword);

}
