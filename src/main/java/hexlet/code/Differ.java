package hexlet.code;

import static hexlet.code.DifferBuild.buildDiff;
import static hexlet.code.Parser.parser;
import static hexlet.code.conversion_format.JsonFormat.jsonFormat;
import static hexlet.code.conversion_format.PlainFormat.plainFormat;
import static hexlet.code.conversion_format.StylishFormat.stylishFormat;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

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
