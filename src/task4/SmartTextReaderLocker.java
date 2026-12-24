package task4;

import java.util.regex.Pattern;

public class SmartTextReaderLocker implements TextReader {
    private final TextReader reader;
    private final Pattern locked;

    public SmartTextReaderLocker(TextReader reader, String regex) {
        this.reader = reader;
        this.locked = Pattern.compile(regex);
    }

    public char[][] read(String fileName) {
        if (locked.matcher(fileName).matches()) {
            System.out.println("Access denied!");
            return null;
        }
        return reader.read(fileName);
    }
}