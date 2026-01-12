package com.example.emprunt.client;

import com.example.emprunt.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// "name" doit correspondre EXACTEMENT au nom du user-microservice dans Eureka
@FeignClient(name = "user-microservice")
public interface UserClient {

    // Cette méthode va appeler GET http://user-microservice/api/users/{id}
    @GetMapping("/api/users/{id}")
    UserDTO getUserById(@PathVariable("id") Long id);
}