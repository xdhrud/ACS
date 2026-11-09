public class Line {
    private Point p1;
    private Point p2;

    public Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public Point getP1() {
        return p1;
    }
    public Point getP2() {
        return p2;
    }

    public double calculateSlope() {
        return ((double) p1.getY() - p2.getY()) / (p1.getX() - p2.getX());
    }

    public String pointSlopeForm() {
        return "(y - " + p1.getY() + ") = " + this.calculateSlope() + "(x - " + p1.getX() + ")";
    }

    public boolean isCoordinateOnLine(Point p) {
        if (p == null) {
            return false;
        }
        double x1 = p1.getX(), x2 = p2.getX();
        double y1 = p1.getY(), y2 = p2.getY(); 

        double a = -(y2 - y1);
        double b = x2 - x1;
        double c = -(a * x1 + b * y1);

        if (a * p.getX() + b * p.getY() + c == 0) {
            return true;
        }
        return false;
    }

    public void shift(int dx, int dy) {
        p1.setX(p1.getX() + dx);
        p1.setY(p1.getY() + dy);
        p2.setX(p2.getX() + dx);
        p2.setY(p2.getY() + dy);
    }

    public boolean isParallelTo(Line other) {
        if (other == null) {
            return false;
        }

        if (this.calculateSlope() == other.calculateSlope()) {
            return true;
        }
        return false;
    }
    
    public Line copy() {
        return new Line(new Point(p1.getX(), p1.getY()), new Point(p2.getX(), p2.getY()));
    }
}
