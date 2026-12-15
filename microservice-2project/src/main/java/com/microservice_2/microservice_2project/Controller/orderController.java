package com.microservice_2.microservice_2project.Controller;

import com.microservice_2.microservice_2project.Dto.orderrequestDto;
import com.microservice_2.microservice_2project.Service.orderservice;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class orderController {
    private final orderservice orderService;

    @GetMapping
    public ResponseEntity<List<orderrequestDto>> getOrders() {
        List<orderrequestDto> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<orderrequestDto> getOrderById(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }
}
