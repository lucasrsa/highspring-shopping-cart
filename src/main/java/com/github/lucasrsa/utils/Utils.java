package com.github.lucasrsa.utils;

import java.text.NumberFormat;
import java.util.Locale;

public class Utils {

    public static double getPercentageValue(double value, double percentage) {
        return value * (percentage / 100);
    }

    public static String getValueString(double value) {
        return NumberFormat.getCurrencyInstance(Locale.CANADA_FRENCH).format(value);
    }

}
