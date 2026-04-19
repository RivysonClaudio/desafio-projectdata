package com.app.entity;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class PersonTest {

    @Test
    void isAgeTest() {
        LocalDate birth = LocalDate.of(2000, 4, 30);
        Person person = new Person("Alice", birth);

        assertEquals(25, person.getAge());
    }
}
