package com.app;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.app.entity.Employee;
import com.app.util.CurrencyUtil;
import com.app.util.DateUtil;
import com.app.util.EmployeePrinter;

public class App {
    public static void main(String[] args) {
        
        List<Employee> employees = new ArrayList<>();

        System.out.println("\n3.1 – Inserir todos os funcionários, na mesma ordem e informações da tabela acima.");

        employees.add(new Employee("Maria"  , DateUtil.parseToLocalDate("18/10/2000"), "Operador"      , new BigDecimal("2009.44")));
        employees.add(new Employee("João"   , DateUtil.parseToLocalDate("12/05/1990"), "Operador"      , new BigDecimal("2284.38")));
        employees.add(new Employee("Caio"   , DateUtil.parseToLocalDate("02/05/1961"), "Coordenador"   , new BigDecimal("9836.14")));
        employees.add(new Employee("Miguel" , DateUtil.parseToLocalDate("14/10/1988"), "Diretor"       , new BigDecimal("19119.88")));
        employees.add(new Employee("Alice"  , DateUtil.parseToLocalDate("05/01/1995"), "Recepcionista" , new BigDecimal("2234.68")));
        employees.add(new Employee("Heitor" , DateUtil.parseToLocalDate("19/11/1999"), "Operador"      , new BigDecimal("1582.72")));
        employees.add(new Employee("Arthur" , DateUtil.parseToLocalDate("31/03/1993"), "Contador"      , new BigDecimal("4071.84")));
        employees.add(new Employee("Laura"  , DateUtil.parseToLocalDate("08/07/1994"), "Gerente"       , new BigDecimal("3017.45")));
        employees.add(new Employee("Heloísa", DateUtil.parseToLocalDate("24/05/2003"), "Eletricista"   , new BigDecimal("1606.85")));
        employees.add(new Employee("Helena" , DateUtil.parseToLocalDate("02/09/1996"), "Gerente"       , new BigDecimal("2799.93")));
        EmployeePrinter.printTable(employees);

        System.out.println("\n3.2 – Remover o funcionário “João” da lista.");

        employees.removeIf(employee -> employee.getName().equals("João"));
        EmployeePrinter.printTable(employees);

        System.out.println("\n3.3 – Imprimir todos os funcionários com todas suas informações, sendo que:");
        System.out.println("• informação de data deve ser exibido no formato dd/mm/aaaa;");
        System.out.println("• informação de valor numérico deve ser exibida no formatado com separador de milhar como ponto e decimal como vírgula.");

        EmployeePrinter.printTable(employees);

        System.out.println("\n3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.");

        for (Employee employee : employees) {
            employee.setSalary(employee.getSalary().multiply(new BigDecimal("1.10")));
        }
        EmployeePrinter.printTable(employees);

        System.out.println("\n3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.");
        System.out.println("\n3.6 – Imprimir os funcionários, agrupados por função.\n");

        Map<String, List<Employee>> employeesByFunction = new HashMap<>();

        for (Employee employee : employees) {
            employeesByFunction.computeIfAbsent(employee.getFunction(), key -> new ArrayList<>()).add(employee);
        }
        EmployeePrinter.printTableByFunction(employeesByFunction);

        System.out.println("\n3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.");

        EmployeePrinter.printTable(employees.stream()
            .filter(employee -> employee.getBirthDate().getMonthValue() == 10 || employee.getBirthDate().getMonthValue() == 12)
            .collect(Collectors.toList()));
        
        System.out.println("\n3.9 – Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.");

        EmployeePrinter.printTableByAge(employees.stream()
            .sorted(Comparator.comparing(Employee::getBirthDate))
            .limit(1)
            .collect(Collectors.toList()));

        System.out.println("\n3.10 – Imprimir a lista de funcionários por ordem alfabética.");

        EmployeePrinter.printTable(employees.stream()
            .sorted(Comparator.comparing(Employee::getName))
            .collect(Collectors.toList()));

        System.out.println("\n3.11 – Imprimir o total dos salários dos funcionários.");

        BigDecimal totalSalary = employees.stream()
            .map(Employee::getSalary)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println(">>> Total dos salários: " + CurrencyUtil.formatToBrazilianCurrency(totalSalary));

        System.out.println("\n3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.");

        BigDecimal minimumSalary = new BigDecimal("1212.00");

        for (Employee employee : employees) {
            System.out.println(
                ">>> Nome: " 
                + String.format("%-10s", employee.getName()) 
                + " | Quantidade de salários mínimos: " 
                + String.format("%5s", employee.getSalary().divide(minimumSalary, 2, RoundingMode.HALF_UP).toString()));
        }
    }
}
