package com.facturacion.simple.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.is;

import com.facturacion.simple.FacturacionSimpleApplication;
import com.facturacion.simple.model.User;
import com.facturacion.simple.repository.UserRepository;
import com.facturacion.simple.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(classes = FacturacionSimpleApplication.class)
@AutoConfigureMockMvc
public class FacturacionSimpleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository; // Autowire the UserRepository

    @BeforeEach
    void setUp() {
        // Delete the test user before each test run
        userRepository.deleteAll();
    }

    private String obtainJwtToken() throws Exception {
        // Your existing method
        User user = new User();
        user.setUsername("testuser");
        user.setPassword("password123");
        authService.registerUser(user);
        return authService.login("testuser", "password123");
    }
}
