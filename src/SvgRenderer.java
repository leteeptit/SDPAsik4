public class SvgRenderer implements Renderer {
    public void begin() {
        System.out.println("<svg xmlns='http://www.w3.org/2000/svg' width='400' height='300'>");
    }

    public void end() {
        System.out.println("</svg>");
    }

    public void circle(Point center, double radius, Rgba color) {
        System.out.println("<circle cx='" + center.x + "' cy='" + center.y + "' r='" + radius +
                "' fill='" + color.toCss() + "'/>");
    }

    public void rectangle(Point origin, double width, double height, Rgba color) {
        System.out.println("<rect x='" + origin.x + "' y='" + origin.y +
                "' width='" + width + "' height='" + height +
                "' fill='" + color.toCss() + "'/>");
    }

    public void triangle(Point a, Point b, Point c, Rgba color) {
        System.out.println("<polygon points='" +
                a.x + "," + a.y + " " +
                b.x + "," + b.y + " " +
                c.x + "," + c.y +
                "' fill='" + color.toCss() + "'/>");
    }
}
