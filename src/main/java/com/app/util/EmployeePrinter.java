package com.app.util;

import java.util.List;
import java.util.Map;

import com.app.entity.Employee;

public class EmployeePrinter {

    private static final String TABLE_FORMAT = "| %-15s | %-12s | %-15s | %-15s |%n";
    private static final int INTERNAL_WIDTH = 64; 

    private static void headerTable() {
        System.out.println("\n|" + "=".repeat(INTERNAL_WIDTH + 4) + "|");
        System.out.printf(TABLE_FORMAT, "NOME", "DATA NASC.", "FUNÇÃO", "SALÁRIO");
        System.out.println("|" + "-".repeat(INTERNAL_WIDTH + 4) + "|");
    }

    private static void footerTable() {
        System.out.println("|" + "=".repeat(INTERNAL_WIDTH + 4) + "|\n");
    }

    public static void printTable(List<Employee> employees) {
        headerTable();
        for (Employee emp : employees) {
            System.out.printf(TABLE_FORMAT, 
                emp.getName(), 
                DateUtil.formatToBrazilianDate(emp.getBirthDate()), 
                emp.getFunction(), 
                CurrencyUtil.formatToBrazilianCurrency(emp.getSalary())
            );
        }
        footerTable();
    }

    public static void printTableByFunction(Map<String, List<Employee>> employeesByFunction) {
        employeesByFunction.forEach((function, list) -> {
            System.out.println(">>> FUNÇÃO: " + function.toUpperCase());
            printTable(list);
        });
    }

    public static void printTableByAge(List<Employee> employees) {
        employees.forEach(employee -> {
            System.out.println(">>> Nome: " + String.format("%-10s", employee.getName()) + " | Idade: " + String.format("%5s", employee.getAge()));
        });
    }
}