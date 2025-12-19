package com.osanda.helloworld;

import com.osanda.helloworld.dto.GreetingResponse;
import com.osanda.helloworld.exception.InvalidInputException;
import com.osanda.helloworld.service.GreetingService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GreetingServiceTest {

    private final GreetingService greetingService = new GreetingService();

    @Test
    void testGreet_ValidName_Alice() {
        GreetingResponse response = greetingService.greet("Alice");
        assertEquals("Hello Alice", response.message());
    }

    @Test
    void testGreet_ValidName_Mike() {
        GreetingResponse response = greetingService.greet("Mike");
        assertEquals("Hello Mike", response.message());
    }

    @Test
    void testGreet_InvalidName_Noddy() {
        InvalidInputException exception = assertThrows(InvalidInputException.class, () -> greetingService.greet("Noddy"));
        assertEquals("Invalid Input", exception.getMessage());
    }

    @Test
    void testGreet_InvalidName_Zoe() {
        assertThrows(InvalidInputException.class, () -> greetingService.greet("Zoe"));
    }

    @Test
    void testGreet_MissingName() {
        assertThrows(InvalidInputException.class, () -> greetingService.greet(null));
    }

    @Test
    void testGreet_EmptyName() {
        assertThrows(InvalidInputException.class, () -> greetingService.greet(""));
    }

    @Test
    void testGreet_BlankName() {
        assertThrows(InvalidInputException.class, () -> greetingService.greet("   "));
    }

    @Test
    void testGreet_CaseInsensitive_alice() {
        GreetingResponse response = greetingService.greet("alice");
        assertEquals("Hello alice", response.message());
    }
}
