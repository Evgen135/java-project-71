package hexlet.code.conversion_format;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import tools.jackson.databind.ObjectMapper;

public class JsonFormat {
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
