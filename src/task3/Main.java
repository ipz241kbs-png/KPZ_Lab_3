package task3;

public class Main {
    public static void main(String[] args) {
        Renderer vector = new VectorRenderer();
        Renderer raster = new RasterRenderer();

        Shape[] shapes = {
                new Circle(vector), new Circle(raster),
                new Square(vector), new Square(raster),
                new Triangle(vector), new Triangle(raster)
        };

        for (Shape shape : shapes) {
            shape.draw();
        }
    }
}