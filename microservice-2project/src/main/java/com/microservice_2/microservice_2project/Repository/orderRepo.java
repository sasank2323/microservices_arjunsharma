package com.microservice_2.microservice_2project.Repository;

import com.microservice_2.microservice_2project.Entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface orderRepo extends JpaRepository<Orders, Long> {
}
