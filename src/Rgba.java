public class Rgba {
    public int r, g, b;
    public double a;

    public Rgba(int r, int g, int b, double a) {
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
    }

    public String toCss() {
        return "rgba(" + r + "," + g + "," + b + "," + a + ")";
    }

    public String toString() {
        return toCss();
    }
}
