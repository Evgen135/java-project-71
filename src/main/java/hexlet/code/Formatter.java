package hexlet.code;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import tools.jackson.databind.ObjectMapper;

public class Formatter {

    public static String valueProcessing(Object value) {
        if (value instanceof Map<?, ?>
                || value instanceof Collection<?>
                || (value != null && value.getClass().isArray())) {
            return "[complex value]";
        }
        if (value instanceof String) {
            return "'" + value + "'";
        }
        return String.valueOf(value);
    }

    public static String stylishFormat(List<Map<String, Object>> diff) {

        StringBuilder diffstylish = new StringBuilder("{\n");

        for (Map<String, Object> entry : diff) {
            String key = (String) entry.get("key");
            String status = (String) entry.get("status");
            Object value = entry.get("value");
            switch (status) {
                case "unchanged" -> diffstylish.append("    " + key + ": " + value + "\n");
                case "changed" -> {
                    diffstylish.append("  - " + key + ": " + entry.get("oldValue") + "\n");
                    diffstylish.append("  + " + key + ": " + entry.get("newValue") + "\n");
                }
                case "removed" -> diffstylish.append("  - " + key + ": " + value + "\n");
                case "added" -> diffstylish.append("  + " + key + ": " + value + "\n");
            }
        }

        diffstylish.append("}");
        return diffstylish.toString();
    }

    public static String plainFormat(List<Map<String, Object>> diff) {
        StringBuilder diffstylish = new StringBuilder("\n");
        for (Map<String, Object> entry : diff) {
            String key = (String) entry.get("key");
            String status = (String) entry.get("status");

            switch (status) {
                case "changed" -> {
                    diffstylish.append(
                            "Property '"
                                    + key
                                    + "' was updated. From "
                                    + valueProcessing(entry.get("oldValue"))
                                    + " to "
                                    + valueProcessing(entry.get("newValue"))
                                    + "\n");
                }

                case "removed" -> diffstylish.append("Property '" + key + "' was removed\n");
                case "added" ->
                        diffstylish.append(
                                "Property '"
                                        + key
                                        + "' was added with value: "
                                        + valueProcessing(entry.get("value"))
                                        + "\n");
            }
        }
        return diffstylish.toString().trim();
    }

    public static String jsonFormat(List<Map<String, Object>> diff) throws Exception {
        ObjectMapper result = new ObjectMapper();
        List<Map<String, Object>> jsonList = new ArrayList<>();
        for (Map<String, Object> entry : diff) {
            Map<String, Object> jsonEntry = new LinkedHashMap<>();
            String status = (String) entry.get("status");
            jsonEntry.put("status", status);
            jsonEntry.put("key", entry.get("key"));

            switch (status) {
                case "unchanged" -> jsonEntry.put("value", entry.get("value"));
                case "changed" -> {
                    jsonEntry.put("valueOld", entry.get("oldValue"));
                    jsonEntry.put("valueNew", entry.get("newValue"));
                }
                case "removed" -> jsonEntry.put("value", entry.get("value"));
                case "added" -> jsonEntry.put("value", entry.get("value"));
            }
            jsonList.add(jsonEntry);
        }

        return result.writerWithDefaultPrettyPrinter().writeValueAsString(jsonList).trim();
    }
}
