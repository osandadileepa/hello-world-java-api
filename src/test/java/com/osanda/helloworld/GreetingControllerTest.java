package com.osanda.helloworld;

import com.osanda.helloworld.controller.GreetingController;
import com.osanda.helloworld.dto.GreetingResponse;
import com.osanda.helloworld.exception.InvalidInputException;
import com.osanda.helloworld.handler.GlobalExceptionHandler;
import com.osanda.helloworld.service.GreetingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GreetingControllerTest {

    private MockMvc mockMvc;
    private GreetingService greetingService;

    @BeforeEach
    void setUp() {
        greetingService = Mockito.mock(GreetingService.class);
        GreetingController greetingController = new GreetingController(greetingService);
        mockMvc = MockMvcBuilders.standaloneSetup(greetingController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void testValidName_Alice() throws Exception {
        when(greetingService.greet("Alice")).thenReturn(new GreetingResponse("Hello Alice"));

        mockMvc.perform(get("/hello-world").param("name", "Alice"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello Alice"));
    }

    @Test
    void testInvalidName_Noddy() throws Exception {
        when(greetingService.greet("Noddy")).thenThrow(new InvalidInputException("Invalid Input"));

        mockMvc.perform(get("/hello-world").param("name", "Noddy"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }

    @Test
    void testEmptyName_ShouldReturnBadRequest() throws Exception {
        when(greetingService.greet("")).thenThrow(new InvalidInputException("Invalid Input"));

        mockMvc.perform(get("/hello-world").param("name", ""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }

    @Test
    void testBlankName_ShouldReturnBadRequest() throws Exception {
        when(greetingService.greet("  ")).thenThrow(new InvalidInputException("Invalid Input"));

        mockMvc.perform(get("/hello-world").param("name", "  "))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }

    @Test
    void testMissingName_ShouldReturnBadRequest() throws Exception {
        when(greetingService.greet(null)).thenThrow(new InvalidInputException("Invalid Input"));

        mockMvc.perform(get("/hello-world")) // No parameter added
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }
}
