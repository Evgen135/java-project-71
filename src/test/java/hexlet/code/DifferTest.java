package hexlet.code;

import static hexlet.code.Differ.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.ObjectMapper;

public class DifferTest {

    private String readFixture(String fileName) throws Exception {
        Path path =
                Paths.get("src/test/resources/filesExample", fileName).toAbsolutePath().normalize();
        return Files.readString(path).replace("\r\n", "\n").trim();
    }

    private String path1 = "src/test/resources/filesExample/file1.";
    private String path2 = "src/test/resources/filesExample/file2.";

    //    private String pathYaml1 = "src/test/resources/filesExample/file1.yaml";
    //    private String pathYaml2 = "src/test/resources/filesExample/file2.yaml";

    public String convertedFile(String filePathNoFormat, String format) throws Exception {
        return filePathNoFormat + format;
    }

    @ParameterizedTest
    @ValueSource(strings = {"json", "yaml"})
    public void testFormatToStylish(String format) throws Exception {
        String expected = readFixture("expected_stylish.txt");
        String valueTest =
                generate(convertedFile(path1, format), convertedFile(path2, format), "stylish");
        assertEquals(expected, valueTest);
    }

    @ParameterizedTest
    @ValueSource(strings = {"json", "yaml"})
    public void testFormatToPlain(String format) throws Exception {
        String expected = readFixture("expected_plain.txt");
        String valueTest =
                generate(convertedFile(path1, format), convertedFile(path2, format), "plain");
        assertEquals(expected, valueTest);
    }

    // сравнение для json обьектов идет через преобразование в java class так как на windows
    // assertEquals ругается на невидимые знаки в файлах
    @ParameterizedTest
    @ValueSource(strings = {"json", "yaml"})
    public void testFormatToJson(String format) throws Exception {
        String expected = readFixture("expected_json.txt");
        String valueTest =
                generate(convertedFile(path1, format), convertedFile(path2, format), "json");
        ObjectMapper mapper = new ObjectMapper();

        List<?> expectedList = mapper.readValue(expected, List.class);
        List<?> actualList = mapper.readValue(valueTest, List.class);

        assertEquals(expectedList, actualList);
    }

    @ParameterizedTest
    @ValueSource(strings = {"json", "yaml"})
    public void testDefaultToStylish(String format) throws Exception {
        String expected = readFixture("expected_stylish.txt");
        String valueTest = generate(convertedFile(path1, format), convertedFile(path2, format));
        assertEquals(expected, valueTest);
    }
}
