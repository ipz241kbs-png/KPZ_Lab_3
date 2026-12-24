package task3;

public abstract class Shape {
    private final Renderer renderer;      // це і є міст

    protected Shape(Renderer renderer) {
        this.renderer = renderer;
    }

    protected abstract String getName();

    public void draw() {
        renderer.render(getName());
    }
}