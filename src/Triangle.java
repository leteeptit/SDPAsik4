public class Triangle extends Shape {
    private Point a, b, c;

    public Triangle(Renderer renderer, Point a, Point b, Point c, Rgba color) {
        super(renderer, color);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public void draw() {
        renderer.triangle(a, b, c, color);
    }
}
