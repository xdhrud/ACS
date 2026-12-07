public class Triangle extends Polygon implements Scalable{
    private double base;
    private double height;

    public Triangle(int base, int height) {
        this();
        this.base = Math.max(0, base);
        this.height = Math.max(0, height);
    }

    public Triangle() {
        super(3);
        base = 3;
        height = 4;
    }

    public void setBase(int base) {
        this.base = base;
    }
    public void setHeight(int height) {
        this.height = height;
    }

    public double getArea() {
        return base * height / 2;
    }

    public String toString() {
        String ans = "";
        ans += super.toString();
        ans += " This shape is a triangle with base " + base + 
                ", height " + height + ", and area " + getArea() + ".";
        return ans;
    }

    public void scale(double factor) {
        base *= factor;
        height *= factor;
    }
}
