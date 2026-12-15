package com.microservice_1.microservice_1project.service;

import com.microservice_1.microservice_1project.dto.productDto;
import com.microservice_1.microservice_1project.repository.productrepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class productService {
    private ModelMapper modelMapper;
    private productrepo productrepo;

    public List<productDto> getallinventory() {
        log.info("Fetching all products from the inventory");
        List<productDto> products = productrepo.findAll().stream()
                .map(product -> modelMapper.map(product, productDto.class))
                .toList();
        return products;
    }

    public ResponseEntity<productDto> getproductbyid(Long product_id) {
        log.info("Fetching product with ID: {}", product_id);
        return productrepo.findById(product_id)
                .map(product -> ResponseEntity.ok(modelMapper.map(product, productDto.class)))
                .orElse(ResponseEntity.notFound().build());
    }
}
