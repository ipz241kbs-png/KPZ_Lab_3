package task4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SmartTextReader implements TextReader {
    public char[][] read(String fileName) {
        try (BufferedReader reader = Files.newBufferedReader(Path.of(fileName))) {
            return reader.lines()
                    .map(String::toCharArray)
                    .toArray(char[][]::new);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}