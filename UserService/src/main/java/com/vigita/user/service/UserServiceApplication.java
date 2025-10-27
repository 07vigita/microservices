package com.vigita.user.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class UserServiceApplication {

//    @Bean
//    @LoadBalanced //it will distribute the load , when there is more than one instance
//    public RestTemplate restTemplate(){
//        return new RestTemplate();
//
//        // this manual creation can be created in a different config file by creating a bean class , and
//        // annotating it with @Bean
//    }

    public static void main(String[] args) {


        SpringApplication.run(UserServiceApplication.class, args);




	}


}
