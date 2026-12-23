package com.edutech.progressive;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class DayNineTest {

    @Test
    public void testIplApplicationSpringBootConfiguration_Day9() {

        SpringBootApplication annotation = IplApplication.class.getAnnotation(SpringBootApplication.class);

        assertTrue(annotation != null,
                "IplApplication must have @SpringBootApplication annotation");
    }
}