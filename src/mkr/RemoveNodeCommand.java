package mkr;

import task5.LightElementNode;
import task5.LightNode;

public class RemoveNodeCommand implements Command {
    private final LightElementNode parent;
    private final LightNode child;
    private int index;

    public RemoveNodeCommand(LightElementNode parent, LightNode child) {
        this.parent = parent;
        this.child = child;
    }

    public void execute() {
        index = parent.getChildren().indexOf(child);
        parent.remove(child);
    }

    public void undo() {
        if (index >= 0) parent.insert(index, child);
    }
}