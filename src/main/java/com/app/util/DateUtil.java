package com.app.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    private static final DateTimeFormatter BRAZILIAN_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static LocalDate parseToLocalDate(String date) {
        return LocalDate.parse(date, BRAZILIAN_FORMATTER);
    }

    public static String formatToBrazilianDate(LocalDate date) {
        return date.format(BRAZILIAN_FORMATTER);
    }
}
