package task4;

import java.io.UncheckedIOException;

public class SmartTextChecker implements TextReader {
    private final TextReader reader;

    public SmartTextChecker(TextReader reader) {
        this.reader = reader;
    }

    public char[][] read(String fileName) {
        try {
            char[][] text = reader.read(fileName);
            if (text == null) return null;      // доступ заборонено

            System.out.println("Файл успішно відкрито: " + fileName);
            System.out.println("Файл успішно прочитано");
            System.out.println("Файл успішно закрито");

            int symbols = 0;
            for (char[] line : text) symbols += line.length;
            System.out.println("Рядків: " + text.length + ", символів: " + symbols);
            return text;
        } catch (UncheckedIOException e) {
            System.out.println("Не вдалося прочитати файл: " + fileName);
            return null;
        }
    }
}