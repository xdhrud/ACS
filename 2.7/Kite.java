public class Kite extends Polygon {
    private double diagonal1;
    private double diagonal2;

    public Kite(int diagonal1, int diagonal2) {
        this();
        this.diagonal1 = Math.max(0, diagonal1);
        this.diagonal2 = Math.max(0, diagonal2);
    }

    public Kite() {
        super(4);
        diagonal1 = 4;
        diagonal2 = 2;
    }

    @Override
    public double getArea() {
        return diagonal1 * diagonal2 / 2.0;
    }

    public String toString() {
        String ans = "";
        ans += super.toString();
        ans += " This shape is a rectangle with diagonals " 
            + diagonal1 + " and " + diagonal2 + ", and area " + getArea() + ".";
        return ans;
    }
}
