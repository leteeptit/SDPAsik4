public class Main {
    public static void main(String[] args) {
        Renderer console = new ConsoleRenderer();
        Renderer svg = new SvgRenderer();

        console.begin();
        new Circle(console, new Point(100, 100), 40, new Rgba(255, 0, 0, 1)).draw();
        new Rectangle(console, new Point(160, 60), 80, 50, new Rgba(0, 120, 255, 1)).draw();
        new Triangle(console,
                new Point(280, 40),
                new Point(320, 120),
                new Point(260, 120),
                new Rgba(0, 200, 100, 1)).draw();
        console.end();

        System.out.println();
        svg.begin();
        new Circle(svg, new Point(80, 80), 50, new Rgba(240, 180, 0, 0.8)).draw();
        new Rectangle(svg, new Point(160, 100), 100, 60, new Rgba(0, 100, 200, 0.7)).draw();
        new Triangle(svg,
                new Point(280, 100),
                new Point(340, 200),
                new Point(240, 200),
                new Rgba(80, 180, 80, 0.85)).draw();
        svg.end();
    }
}
