package task5;

public abstract class LightNode {
    protected LightNode() {
        onCreated();
    }

    // шаблонний метод
    public final String outerHTML() {
        String html = renderHTML();
        onRendered(html);
        return html;
    }
    public void accept(NodeVisitor visitor) {}

    protected abstract String renderHTML();
    public abstract String innerHTML();

    // хуки
    protected void onCreated() {}
    protected void onInserted(LightNode child) {}
    protected void onRemoved(LightNode child) {}
    protected void onClassListApplied() {}
    protected void onTextRendered() {}
    protected void onRendered(String html) {}
}