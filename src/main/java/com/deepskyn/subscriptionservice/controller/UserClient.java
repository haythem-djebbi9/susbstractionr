package com.deepskyn.subscriptionservice.controller;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "MICROSERVICEUSER")
// EXACTEMENT comme dans Eureka (ton screenshot)
public interface UserClient {

    @GetMapping("/api/users/{id}")
    UserDto getUserById(@PathVariable("id") String id);
}