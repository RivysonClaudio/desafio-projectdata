package com.app.entity;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class PersonTest {

    @Test
    void isBirthDateInBrazilianFormatTest() {
        LocalDate birth = LocalDate.of(1995, 1, 5);
        Person person = new Person("Alice", birth);

        assertEquals("05/01/1995", person.getBirthDateBrazilianFormat());
    }

    @Test
    void isAgeTest() {
        LocalDate birth = LocalDate.of(2000, 4, 30);
        Person person = new Person("Alice", birth);

        assertEquals(25, person.getAge());
    }
}
