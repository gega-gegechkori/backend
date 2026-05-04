package ge.ibsu.demo.services;

import ge.ibsu.demo.entities.Order;
import ge.ibsu.demo.entities.enums.OrderStatus;
import ge.ibsu.demo.repositories.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> search(String name, OrderStatus status) {
        return orderRepository.searchOrders(name, status);
    }

    public Order createOrder(Order order) {
        if (order.getCreatedAt() == null) {
            order.setCreatedAt(LocalDateTime.now());
        }
        return orderRepository.save(order);
    }
    //---------------------------------------------------------------
    @Transactional
    public Order updateOrderStatus(Long id, OrderStatus newStatus) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(newStatus);

        return orderRepository.save(order);
    }

    //------------------------------------------------------------------------
}
