package task5;

public interface ElementState {
    String render(LightElementNode element);
    ElementState toggle();
}