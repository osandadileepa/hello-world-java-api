package com.osanda.helloworld.service;

import com.osanda.helloworld.dto.GreetingResponse;
import com.osanda.helloworld.exception.InvalidInputException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Slf4j
@Service
public class GreetingService {

    public GreetingResponse greet(String name) {
        if (name == null || name.isBlank()) {
            log.warn("Validation failed: Name is null or empty");
            throw new InvalidInputException("Invalid Input");
        }

        String trimmedName = name.strip();
        char firstChar = Character.toUpperCase(trimmedName.charAt(0));

        if (firstChar >= 'A' && firstChar <= 'M') {
            log.info("Validation successful for name: {}", trimmedName);
            return new GreetingResponse("Hello " + trimmedName);
        } else if (firstChar >= 'N' && firstChar <= 'Z') {
            log.warn("Validation failed: Name '{}' starts with N-Z range", trimmedName);
            throw new InvalidInputException("Invalid Input");
        } else {
            log.warn("Validation failed: Name '{}' starts with invalid character", trimmedName);
            throw new InvalidInputException("Invalid Input");
        }
    }
}
