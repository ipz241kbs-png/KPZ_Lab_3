package task6;

import task5.LightNode;

public class FlyElementNode extends LightNode {
    private final ElementType type;     // спільний для багатьох елементів
    private final LightNode child;      // унікальний вміст

    public FlyElementNode(ElementType type, LightNode child) {
        this.type = type;
        this.child = child;
    }

    @Override
    public String innerHTML() { return child.outerHTML(); }

    @Override
    protected String renderHTML() {
        return "<" + type.tag() + " class=\"" + String.join(" ", type.cssClasses()) + "\">"
                + innerHTML() + "</" + type.tag() + ">\n";
    }
}