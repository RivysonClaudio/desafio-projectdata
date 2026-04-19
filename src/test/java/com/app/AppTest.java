package com.app;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void mainMethod_isPresent() throws NoSuchMethodException {
        assertNotNull(App.class.getMethod("main", String[].class));
    }
}
