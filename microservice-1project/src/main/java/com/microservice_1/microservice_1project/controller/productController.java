package com.microservice_1.microservice_1project.controller;

import com.microservice_1.microservice_1project.dto.productDto;
import com.microservice_1.microservice_1project.service.productService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/productService")
public class productController {

        private productService productservice;

        @GetMapping
        public ResponseEntity<List<productDto>> getallinventory()
        {
           List<productDto> productDtos= productservice.getallinventory();
           return ResponseEntity.ok(productDtos);
        }

        @GetMapping("{id}")
        public ResponseEntity<productDto> getproductbyid(Long id)
        {
            productDto productDto= productservice.getproductbyid(id).getBody();
            return ResponseEntity.ok(productDto);
        }


}
