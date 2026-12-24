package task4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("text.txt"), "Hello\nProxy pattern\nJava");
        Files.writeString(Path.of("secret.txt"), "password");

        System.out.println("--- Логування ---");
        TextReader checker = new SmartTextChecker(new SmartTextReader());
        checker.read("text.txt");

        System.out.println("\n--- Обмеження доступу ---");
        TextReader locker = new SmartTextReaderLocker(checker, "secret.*");
        locker.read("secret.txt");
        locker.read("text.txt");
    }
}