package com.microservice_1.microservice_1project.repository;

import com.microservice_1.microservice_1project.Entity.product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface productrepo extends JpaRepository<product, Long> {

}
