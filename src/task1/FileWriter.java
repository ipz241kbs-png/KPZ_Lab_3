package task1;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileWriter {
    private final Path path;

    public FileWriter(String fileName) {
        path = Path.of(fileName);
    }

    public void write(String text) {
        try {
            Files.writeString(path, text,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public void writeLine(String text) {
        write(text + System.lineSeparator());
    }
}