package hexlet.code;

import java.util.Map;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.dataformat.yaml.YAMLMapper;

public class Parser {

    public static Map<String, Object> parser(String content, String format) throws Exception {
        if (format.toLowerCase().equals("json")) {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(content, Map.class);
        } else if (format.toLowerCase().equals("yaml") || format.toLowerCase().equals("yml")) {
            ObjectMapper mapper = new YAMLMapper();
            return mapper.readValue(content, Map.class);
        } else {
            throw new Exception("Unsupported format");
        }
    }
}
