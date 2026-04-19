package com.app.util;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CurrencyUtilTest {

    @ParameterizedTest
    @CsvSource({
        "2009.44, '2.009,44'",
        "2284.38, '2.284,38'",
        "19119.88, '19.119,88'",
        "0, '0,00'",
        "0.1, '0,10'"
    })
    void formatToBrazilianCurrencyThousandDotDecimalCommaTest(String plain, String expected) {
        assertEquals(expected.replace("'", ""), CurrencyUtil.formatToBrazilianCurrency(new BigDecimal(plain)));
    }

    @Test
    void formatToBrazilianCurrencyPreservesTwoDecimalsTest() {
        assertEquals("1.212,00", CurrencyUtil.formatToBrazilianCurrency(new BigDecimal("1212.00")));
    }
}
