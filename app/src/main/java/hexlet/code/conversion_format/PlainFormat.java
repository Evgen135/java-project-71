package hexlet.code.conversion_format;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public class PlainFormat {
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
}
