package ge.ibsu.demo.repositories;

import ge.ibsu.demo.dto.ProductStats;
import ge.ibsu.demo.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("SELECT new ge.ibsu.demo.dto.ProductStats(p.category, AVG(p.price)) " +
            "FROM Product p GROUP BY p.category")
    List<ProductStats> getProductStatsByCategory();

    //-----------------------------------------------------------------------------------
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.price = p.price * 0.9 WHERE p.category = :category")
    int bulkUpdatePriceByCategory(@Param("category") String category);
    //--------------------------------------------------------------------------------------------

}
