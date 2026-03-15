package ro.ces.duplicationdemo.service;

import java.util.List;

public class InventoryCsvExporter {
    public String export(List<String[]> rows) {
        StringBuilder builder = new StringBuilder();
        builder.append("type,id,name,value\n");
        for (String[] row : rows) {
            builder.append(sanitize(row[0])).append(',');
            builder.append(sanitize(row[1])).append(',');
            builder.append(sanitize(row[2])).append(',');
            builder.append(sanitize(row[3])).append('\n');
        }
        return builder.toString();
    }

    private String sanitize(String value) {
        if (value == null) {
            return "";
        }
        String trimmed = value.trim();
        if (trimmed.contains(",") || trimmed.contains("\"")) {
            return "\"" + trimmed.replace("\"", "\"\"") + "\"";
        }
        return trimmed;
    }
}