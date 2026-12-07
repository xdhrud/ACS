public class Rectangle extends Polygon implements Scalable, HasPerimeter {
    private double length;
    private double width;

    public Rectangle(int length, int width) {
        this();
        this.length = Math.max(0, length);
        this.width = Math.max(0, width);
    }

    public Rectangle() {
        super(4);
        length = 4;
        width = 3;
    }

    public void setLength(int length) {
        this.length = Math.max(0, length);
    }
    public void setWidth(int width) {
        this.width = Math.max(0, width);
    }

    public double getArea() {
        return length*width;
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public String toString() {
        String ans = "";
        ans += super.toString();
        ans += " This shape is a rectangle with length " 
            + length + ", width " + width + ", and area " + getArea() + ".";
        return ans;
    }

    public boolean isSquare() {
        if (length == width) {
            return true;
        }
        return false;
    }

    public void scale(double factor) {
        length *= factor;
        width *= factor;
    }
}