package com.microservice_2.microservice_2project.Dto;

import lombok.Data;

@Data
public class OrderRequestItemDto {

    private Long id;
    private Long productId;
    private Integer quantity;
}
