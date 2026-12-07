public class Square extends Rectangle {
    public Square(int sideLength) {
        super(sideLength, sideLength);
    }

    public Square() {
        this(4);
    }

    public void setLength(int length) {
        super.setLength(length);
        super.setWidth(length);
    }
    public void setWidth(int width) {
        super.setLength(width);
        super.setWidth(width);
    }

    public double getPerimeter() {
        return 4 * getWidth();w
    }

    public String toString() {
        String ans = "";
        ans += super.toString();
        ans += " This shape is also a square.";
        return ans;
    }
}
