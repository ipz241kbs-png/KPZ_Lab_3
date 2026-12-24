package task3;

public class Circle extends Shape {
    public Circle(Renderer renderer) { super(renderer); }

    @Override
    protected String getName() { return "Circle"; }
}