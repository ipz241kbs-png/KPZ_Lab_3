package task5;

public class VisibleState implements ElementState {
    public String render(LightElementNode element) { return element.renderVisible(); }

    public ElementState toggle() { return new HiddenState(); }
}