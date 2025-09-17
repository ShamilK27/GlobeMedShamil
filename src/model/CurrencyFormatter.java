package model;

import java.text.DecimalFormat;

public class CurrencyFormatter {
    public static String formatCurrency(double value) {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        return "LKR " +df.format(value);
    }
}
