package com.app.entity;

import java.time.LocalDate;
import java.time.Period;

import com.app.util.DateUtil;

public class Person {

    private String name;
    private LocalDate birthDate;

    public Person(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }
    
    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getBirthDateBrazilianFormat() {
        return DateUtil.formatToBrazilianDate(birthDate);
    }

    public int getAge() {
        return Period.between(this.birthDate, LocalDate.now()).getYears();
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", birthDate=" + birthDate + "]";
    }
}
