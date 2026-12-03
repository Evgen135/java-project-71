package hexlet.code;

import static hexlet.code.Formatter.*;
import static hexlet.code.Parser.parser;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class Differ {

    public static String generate(String filePath1, String filePath2, String format)
            throws Exception {

        Map<String, Object> parseFile1 = getData(filePath1);
        Map<String, Object> parseFile2 = getData(filePath2);

        List<Map<String, Object>> diff = buildDiff(parseFile1, parseFile2);

        return switch (format) {
            case "plain" -> plainFormat(diff);
            case "stylish" -> stylishFormat(diff);
            case "json" -> jsonFormat(diff);
            default -> throw new Exception("Invalid format");
        };
    }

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

    public static String generate(String filePath1, String filePath2) throws Exception {
        return generate(filePath1, filePath2, "stylish");
    }

    public static Map<String, Object> getData(String filePath) throws Exception {
        String content = Files.readString(Paths.get(filePath).normalize());
        int indFormat = filePath.lastIndexOf(".") + 1;
        String format = filePath.substring(indFormat);
        return parser(content, format);
    }
}
