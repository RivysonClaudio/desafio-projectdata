package com.app.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.app.util.CurrencyUtil;

public class Employee extends Person {

    private String function;
    private BigDecimal salary;

    public Employee(String name, LocalDate birthDate, String function, BigDecimal salary) {
        super(name, birthDate);

        this.function = function;
        this.salary = salary;
    }

    public String getFunction() {
        return function;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public String getSalaryBrazilianFormat() {
        return CurrencyUtil.formatToBrazilianCurrency(salary);
    }

    public void setFunction(String function) {
        this.function = function;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee [name=" + getName() + ", birthDate=" + getBirthDate() + ", function=" + function + ", salary=" + salary + "]";
    }

    public Boolean isAdult() {
        int adultAge = 18;
        return getBirthDate().isBefore(LocalDate.now().minusYears(adultAge));
    }
}
