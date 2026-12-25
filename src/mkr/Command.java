package mkr;

public interface Command {
    void execute();
    void undo();
}