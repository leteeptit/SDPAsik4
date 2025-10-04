public class Rectangle extends Shape {
    private Point origin;
    private double width;
    private double height;

    public Rectangle(Renderer renderer, Point origin, double width, double height, Rgba color) {
        super(renderer, color);
        this.origin = origin;
        this.width = width;
        this.height = height;
    }

    public void draw() {
        renderer.rectangle(origin, width, height, color);
    }
}
