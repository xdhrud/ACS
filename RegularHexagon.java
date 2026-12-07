public class RegularHexagon extends Polygon {
    private double sideLength;
    public RegularHexagon(double sideLength) {
        this();
        this.sideLength = sideLength;
    }
    public RegularHexagon() {
        super(6);
    }

    public double getArea() {
        return (3 * Math.sqrt(3) / 2) * sideLength * sideLength;
    }

    public String toString() {
        String ans = super.toString();
        return ans + " This is also a regular hexagon with side length " + sideLength + " and area " + getArea() + ".";
    }
}
