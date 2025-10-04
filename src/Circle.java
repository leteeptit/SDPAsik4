public class Circle extends Shape {
    private Point center;
    private double radius;

    public Circle(Renderer renderer, Point center, double radius, Rgba color) {
        super(renderer, color);
        this.center = center;
        this.radius = radius;
    }

    public void draw() {
        renderer.circle(center, radius, color);
    }
}
