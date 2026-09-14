public class Rectangle {
    private int length;
    private int width;

    public Rectangle(int newLength, int newWidth) {
        length = newLength;
        width = newWidth;
    }

    public Rectangle() {
        length = 67;
        width = 21;
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public void setLength(int newLength) {
        length = newLength;
    }

    public void setWidth(int newWidth) {
        width = newWidth;
    }

    public int calculateArea() {
        return width * length;
    }

    public int calculatePerimeter() {
        return 2 * (width + length);
    }

    public double calculateDiagonal() {
        return Math.sqrt(width * width + length * length);
    }
    
    public String toString() {
        return "This rectangle has length " + length + " and width " + width + " .\n";
    }

    public boolean equals(Rectangle other) {
        if (this.width == other.width && this.length == other.length) { return true; }
        return false;
    }
}