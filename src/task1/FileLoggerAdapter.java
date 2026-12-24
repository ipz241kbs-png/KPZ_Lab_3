package task1;

public class FileLoggerAdapter extends Logger {
    private final FileWriter writer;

    public FileLoggerAdapter(FileWriter writer) {
        this.writer = writer;
    }

    @Override
    public void log(String message)   { writer.writeLine("[LOG] " + message); }

    @Override
    public void error(String message) { writer.writeLine("[ERROR] " + message); }

    @Override
    public void warn(String message)  { writer.writeLine("[WARN] " + message); }
}