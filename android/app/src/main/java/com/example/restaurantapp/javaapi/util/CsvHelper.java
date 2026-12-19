package com.example.restaurantapp.javaapi.util;

import java.util.List;

public final class CsvHelper {
    private CsvHelper() {}
    public static String toCsv(List<String[]> rows) {
        StringBuilder sb = new StringBuilder();
        for (String[] row : rows) {
            for (int i = 0; i < row.length; i++) {
                if (i > 0) sb.append(',');
                sb.append('"').append(String.valueOf(row[i] == null ? "" : row[i]).replace("\"", "\"\"")).append('"');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
