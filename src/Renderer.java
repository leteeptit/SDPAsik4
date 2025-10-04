public interface Renderer {
    void begin();
    void end();
    void circle(Point center, double radius, Rgba color);
    void rectangle(Point origin, double width, double height, Rgba color);
    void triangle(Point a, Point b, Point c, Rgba color);
}
