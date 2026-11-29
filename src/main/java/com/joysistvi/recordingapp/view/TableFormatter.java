package com.joysistvi.recordingapp.view;

public class TableFormatter {

    private TableFormatter() {
    }

    public static String truncate(String value, int maxLength) {

        if (value == null) {
            return "";
        }

        if (value.length() <= maxLength) {
            return value;
        }

        if (maxLength <= 3) {
            return value.substring(0, maxLength);
        }

        return value.substring(0, maxLength - 3) + "...";
    }

    public static void printBorder(int... columnWidths) {

        StringBuilder border = new StringBuilder("+");

        for (int width : columnWidths) {
            for (int i = 0; i < width + 2; i++) {
                border.append("-");
            }
            border.append("+");
        }

        System.out.println(border);
    }

    public static void printRow(int[] columnWidths, Object... values) {

        StringBuilder format = new StringBuilder("|");
        Object[] rowValues = new Object[values.length];

        for (int i = 0; i < columnWidths.length; i++) {
            format.append(" %-").append(columnWidths[i]).append("s |");

            String value = values[i] == null ? "" : values[i].toString();
            rowValues[i] = truncate(value, columnWidths[i]);
        }

        System.out.printf(format.append("%n").toString(), rowValues);
    }
}
