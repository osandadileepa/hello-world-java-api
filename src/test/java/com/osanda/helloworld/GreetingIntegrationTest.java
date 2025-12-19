package com.osanda.helloworld;

import com.osanda.helloworld.controller.GreetingController;
import com.osanda.helloworld.handler.GlobalExceptionHandler;
import com.osanda.helloworld.service.GreetingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GreetingIntegrationTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        // Integration of real components: Service -> Controller -> Exception Handler
        GreetingService greetingService = new GreetingService();
        GreetingController greetingController = new GreetingController(greetingService);
        mockMvc = MockMvcBuilders.standaloneSetup(greetingController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void testValidName_Alice() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "Alice"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello Alice"));
    }

    @Test
    void testInvalidName_Noddy() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "Noddy"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }

    @Test
    void testMissingNameParam() throws Exception {
        mockMvc.perform(get("/hello-world"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }

    @Test
    void testEmptyNameParam() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", ""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }
}
