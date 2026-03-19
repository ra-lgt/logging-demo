package com.logging.logging_demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import com.logging.logging_demo.dto.UserRequest;

import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api")
public class HelloController {

    private static final Logger logger = LoggerFactory.getLogger(HelloController.class);
    private final ObjectMapper objectMapper = new ObjectMapper();

    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "Guest") String name) {

        logger.info("Incoming request -> /hello, name={}", name);

        try {
            String response = "Hello " + name + "!";
            logger.debug("Response generated: {}", response);

            return response;

        } catch (Exception e) {
            logger.error("Error occurred while processing /hello", e);
            throw e;
        }
    }


    @PostMapping("/log-user")
    public String logUser(@RequestBody UserRequest request) {

        try {
            // Convert request object → JSON string
            String requestJson = objectMapper.writeValueAsString(request);

            // Log full JSON
            logger.info("Incoming POST /log-user payload: {}", requestJson);

        } catch (Exception e) {
            logger.error("Failed to serialize request body", e);
        }

        return "User data logged successfully!";
    }
}