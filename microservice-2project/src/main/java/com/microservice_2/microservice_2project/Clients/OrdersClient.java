package com.microservice_2.microservice_2project.Clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "microservice-1project", path = "/microservice-1project")
public interface OrdersClient {

    @GetMapping("/productService")
    String getAllProducts();

    @GetMapping("/productService/{id}")
    String getProductById(@PathVariable("id") Long id);
}


//
//In @FeignClient(name = "microservice-1project", path = "/microservice-1project"):
//
//        • name — the service name registered in Eureka (must match spring.application.name of the service you want to call, in
//        microservice-1project/application.properties). OpenFeign asks Eureka for this service's IP and port (e.g. http://<ip>:9003).
//        • path — a URL prefix added before every method mapping in that interface. It matches server.servlet.context-path of the target service
//        (microservice-1project/application.properties).
//
//How they combine into the final URL
//
//@FeignClient(name = "microservice-1project", path = "/microservice-1project")
//public interface OrdersClient {
//    @GetMapping("/productService")
//    String getAllProducts();
//}
//
//name ("microservice-1project")  →  http://<ip>:9003          (from Eureka)
//path ("/microservice-1project") →  /microservice-1project    (context path)
//@GetMapping("/productService")  →  /productService           (controller mapping)
//    ────────────────────────────────────────────────────────────────────────────────
//Final request                   →  GET http://<ip>:9003/microservice-1project/productService