package hexlet.code.conversion_format;

import java.util.List;
import java.util.Map;

public class StylishFormat {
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
}
