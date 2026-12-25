package mkr;

import task5.LightElementNode;
import task5.LightNode;

public class AddNodeCommand implements Command {
    private final LightElementNode parent;
    private final LightNode child;

    public AddNodeCommand(LightElementNode parent, LightNode child) {
        this.parent = parent;
        this.child = child;
    }

    public void execute() { parent.add(child); }

    public void undo() { parent.remove(child); }
}