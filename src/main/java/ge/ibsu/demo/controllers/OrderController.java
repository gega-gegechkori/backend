package ge.ibsu.demo.controllers;

import ge.ibsu.demo.entities.enums.OrderStatus;
import ge.ibsu.demo.repositories.OrderRepository;
import ge.ibsu.demo.entities.Order;
import ge.ibsu.demo.services.OrderService;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

import java.util.List;
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService; // რეპოზიტორის ნაცვლად სერვისი

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/search")
    public List<Order> search(@RequestParam String name, @RequestParam OrderStatus status) {
        return orderService.search(name, status);
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return orderService.createOrder(order);
    }
//------------------------------------------------------------------------------------------
    @PatchMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        return orderService.updateOrderStatus(id, status);
    }
    //---------------------------------------------------------------------------------------------
}
