package com.microservice_1.microservice_1project.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class productDto {
    private Long id;
    private String title;
    private double price;
    private Integer stock;
}
