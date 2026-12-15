package com.microservice_2.microservice_2project.Dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class orderrequestDto {
    private Long id;
    private List<OrderRequestItemDto> items;
    private BigDecimal price;
}
