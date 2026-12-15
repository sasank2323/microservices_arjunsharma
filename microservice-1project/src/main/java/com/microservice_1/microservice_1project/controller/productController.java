package com.microservice_1.microservice_1project.controller;

import com.microservice_1.microservice_1project.dto.productDto;
import com.microservice_1.microservice_1project.service.productService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/productService")
public class productController {

        private final productService productservice;

        @GetMapping
        public ResponseEntity<List<productDto>> getallinventory()
        {
           List<productDto> productDtos= productservice.getallinventory();
           return ResponseEntity.ok(productDtos);
        }

        @GetMapping("{id}")
        public ResponseEntity<productDto> getproductbyid(@PathVariable Long id)
        {
            return productservice.getproductbyid(id);
        }

        @PostMapping
        public ResponseEntity<productDto> addProduct(@RequestBody productDto dto)
        {
            return ResponseEntity.status(HttpStatus.CREATED).body(productservice.addProduct(dto));
        }

        @PostMapping("/bulk")
        public ResponseEntity<List<productDto>> addProducts(@RequestBody List<productDto> dtos)
        {
            return ResponseEntity.status(HttpStatus.CREATED).body(productservice.addProducts(dtos));
        }


}
