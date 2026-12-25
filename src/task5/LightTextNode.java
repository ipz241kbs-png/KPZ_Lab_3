package task5;

public class LightTextNode extends LightNode {
    private final String text;

    public LightTextNode(String text) { this.text = text; }

    @Override
    protected String renderHTML() {
        onTextRendered();
        return text;
    }

    @Override
    public String innerHTML() { return text; }
    @Override
    public void accept(NodeVisitor visitor) {
        visitor.visitText(this);
    }
}
