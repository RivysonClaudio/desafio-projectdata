package com.app.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class EmployeeTest {

    @Test
    void getSalaryBrazilianFormatTest() {
        Employee employee = new Employee(
            "Maria",
            LocalDate.of(2000, 10, 18),
            "Operador",
            new BigDecimal("1000.00")
        );

        assertEquals(employee.getSalaryBrazilianFormat(), "1.000,00");
    }
}
