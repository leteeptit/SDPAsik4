public class ConsoleRenderer implements Renderer {
    public void begin() { System.out.println("[console] begin drawing"); }
    public void end() { System.out.println("[console] end drawing"); }

    public void circle(Point center, double radius, Rgba color) {
        System.out.println("Circle at " + center + " radius=" + radius + " color=" + color);
    }

    public void rectangle(Point origin, double width, double height, Rgba color) {
        System.out.println("Rectangle at " + origin + " width=" + width + " height=" + height + " color=" + color);
    }

    public void triangle(Point a, Point b, Point c, Rgba color) {
        System.out.println("Triangle " + a + ", " + b + ", " + c + " color=" + color);
    }
}
