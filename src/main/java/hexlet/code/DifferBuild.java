package hexlet.code;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class DifferBuild {

    public static List<Map<String, Object>> buildDiff(
            Map<String, Object> parseFile1, Map<String, Object> parseFile2) {
        Set<String> sortKeys = new TreeSet<>();
        sortKeys.addAll(parseFile1.keySet());
        sortKeys.addAll(parseFile2.keySet());

        List<Map<String, Object>> diff = new ArrayList<>();

        for (String key : sortKeys) {
            boolean inFirst = parseFile1.containsKey(key);
            boolean inSecond = parseFile2.containsKey(key);

            Map<String, Object> entry = new LinkedHashMap<>();
            entry.put("key", key);

            if (inFirst && inSecond) {
                Object val1 = parseFile1.get(key);
                Object val2 = parseFile2.get(key);

                if (Objects.equals(val1, val2)) {
                    entry.put("status", "unchanged");
                    entry.put("value", val2);
                } else {
                    entry.put("status", "changed");
                    entry.put("oldValue", val1);
                    entry.put("newValue", val2);
                }
            } else if (inFirst) {
                entry.put("status", "removed");
                entry.put("value", parseFile1.get(key));
            } else {
                entry.put("status", "added");
                entry.put("value", parseFile2.get(key));
            }

            diff.add(entry);
        }
        return diff;
    }
}
