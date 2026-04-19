package com.app.util;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DateUtilTest {

    @ParameterizedTest
    @CsvSource({
        "01/01/2020,2020-01-01",
        "31/12/1999,1999-12-31",
        "02/05/1961,1961-05-02"
    })
    void parseToLocalDateTest(String input, String expectedIso) {
        assertEquals(LocalDate.parse(expectedIso), DateUtil.parseToLocalDate(input));
    }

    @Test
    void formatToBrazilianDateTest() {
        assertEquals("18/10/2000", DateUtil.formatToBrazilianDate(LocalDate.of(2000, 10, 18)));
    }

    @Test
    void parseAndFormatRoundTripTest() {
        String original = "14/10/1988";
        LocalDate date = DateUtil.parseToLocalDate(original);
        assertEquals(original, DateUtil.formatToBrazilianDate(date));
    }
}
