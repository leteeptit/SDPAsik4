public abstract class Shape {
    protected Renderer renderer;
    protected Rgba color;

    public Shape(Renderer renderer, Rgba color) {
        this.renderer = renderer;
        this.color = color;
    }

    public abstract void draw();
}
