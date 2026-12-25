package task5;

import java.util.ArrayList;
import java.util.List;

public class LightElementNode extends LightNode {
    private final String tag;
    private final DisplayType display;
    private final ClosingType closing;
    private final List<String> cssClasses;
    private final List<LightNode> children = new ArrayList<>();

    public LightElementNode(String tag, DisplayType display,
                            ClosingType closing, String... cssClasses) {
        this.tag = tag;
        this.display = display;
        this.closing = closing;
        this.cssClasses = List.of(cssClasses);
    }

    public LightElementNode add(LightNode child) {
        if (closing == ClosingType.SINGLE) {
            throw new IllegalStateException("Одиничний тег не може мати дітей");
        }
        children.add(child);
        return this;
    }

    public int getChildrenCount() { return children.size(); }

    @Override
    public String innerHTML() {
        StringBuilder sb = new StringBuilder();
        for (LightNode child : children) sb.append(child.outerHTML());
        return sb.toString();
    }
    public String getTag() { return tag; }

    public List<LightNode> getChildren() { return List.copyOf(children); }
    public void insert(int index, LightNode child) {
        children.add(index, child);
        onInserted(child);
    }
    String renderVisible() {
        if (!cssClasses.isEmpty()) onClassListApplied();
        String attr = cssClasses.isEmpty()
                ? "" : " class=\"" + String.join(" ", cssClasses) + "\"";
        String end = display == DisplayType.BLOCK ? "\n" : "";

        if (closing == ClosingType.SINGLE) {
            return "<" + tag + attr + "/>" + end;
        }

        boolean blockInside = !children.isEmpty()
                && children.get(0) instanceof LightElementNode e
                && e.display == DisplayType.BLOCK;

        return "<" + tag + attr + ">" + (blockInside ? "\n" : "")
                + innerHTML() + "</" + tag + ">" + end;
    }
    public void remove(LightNode child) {
        if (children.remove(child)) onRemoved(child);
    }
    private ElementState state = new VisibleState();

    @Override
    protected String renderHTML() {
        return state.render(this);
    }

    public void toggleVisibility() {
        state = state.toggle();
    }
    @Override
    public void accept(NodeVisitor visitor) {
        visitor.visitElement(this);
        for (LightNode child : children) child.accept(visitor);
    }
}