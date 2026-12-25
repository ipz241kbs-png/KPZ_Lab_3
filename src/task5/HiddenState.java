package task5;

public class HiddenState implements ElementState {
    public String render(LightElementNode element) { return ""; }

    public ElementState toggle() { return new VisibleState(); }
}