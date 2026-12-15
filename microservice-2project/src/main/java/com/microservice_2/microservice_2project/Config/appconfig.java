package com.microservice_2.microservice_2project.Config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class appconfig {
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
