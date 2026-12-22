package com.microservice_2.microservice_2project.Controller;

import com.microservice_2.microservice_2project.Clients.OrdersClient;
import com.microservice_2.microservice_2project.Dto.orderrequestDto;
import com.microservice_2.microservice_2project.Service.orderservice;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class orderController {
    private final orderservice orderService;
    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;
    private final OrdersClient ordersClient;

    @GetMapping("/services")
    public ResponseEntity<String> getRegisteredServices() {
        List<ServiceInstance> instances = discoveryClient.getInstances("microservice-1project");
        if (instances.isEmpty()) {
            return ResponseEntity.status(503).body("microservice-1project is not available");
        }
        ServiceInstance service = instances.get(0);
        String response = restClient.get()
                .uri(service.getUri() + "/microservice-1project/productService")
                .retrieve()
                .body(String.class);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/services/feign")
    public ResponseEntity<String> getProductsWithFeign() {
        return ResponseEntity.ok(ordersClient.getAllProducts());
    }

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
