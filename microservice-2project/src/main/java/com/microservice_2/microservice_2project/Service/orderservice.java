package com.microservice_2.microservice_2project.Service;

import com.microservice_2.microservice_2project.Dto.orderrequestDto;
import com.microservice_2.microservice_2project.Repository.orderRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class orderservice {

    private final orderRepo orderRepository;
    private final ModelMapper modelMapper;

    public List<orderrequestDto> getAllOrders() {
        List<orderrequestDto> orders = orderRepository.findAll().stream()
                .map(order -> modelMapper.map(order, orderrequestDto.class))
                .toList();
        return orders;
    }

    public orderrequestDto getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .map(order -> modelMapper.map(order, orderrequestDto.class))
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));
    }

}
