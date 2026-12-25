import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;
import oop.ConstructorExample;
import oop.RectangleExample;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class ExamplesTest {
    private static final Path SOURCES = Path.of("src/main/java");

    static Stream<String> examples() throws IOException {
        try (var files = Files.walk(SOURCES)) {
            return files.filter(file -> file.toString().endsWith(".java"))
                    .map(file -> SOURCES.relativize(file).toString())
                    .map(name -> name.replaceAll("\\.java$", "").replaceAll("[/\\\\]", "."))
                    .toList()
                    .stream();
        }
    }

    @ParameterizedTest
    @MethodSource("examples")
    void runs(String example) {
        assertDoesNotThrow(() ->
                Class.forName(example).getMethod("main", String[].class).invoke(null, (Object) new String[0]));
    }

    @Test
    void aSquareNeedsAPositiveSide() {
        assertEquals(81, new ConstructorExample(9).calculateSquareArea());
        assertThrows(IllegalArgumentException.class, () -> new ConstructorExample(0));
    }

    @Test
    void aRectangleNeedsPositiveSides() {
        assertThrows(IllegalArgumentException.class, () -> new RectangleExample(1, -1));
    }
}
