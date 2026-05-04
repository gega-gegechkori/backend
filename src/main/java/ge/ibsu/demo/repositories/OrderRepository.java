package ge.ibsu.demo.repositories;

import ge.ibsu.demo.entities.Order;
import ge.ibsu.demo.entities.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT o FROM Order o WHERE LOWER(o.customerName) LIKE LOWER(CONCAT('%', :name, '%')) " +
            "AND o.status = :status ORDER BY o.createdAt DESC")
        // კარგი პრაქტიკაა @Param-ის მითითება, რომ Hibernate-მა ზუსტად დააკავშიროს ცვლადები
    List<Order> searchOrders(@Param("name") String name, @Param("status") OrderStatus status);
}