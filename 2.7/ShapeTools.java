public class ShapeTools {
    public double totalArea(Polygon[] shapes) {
        double sum = 0;
        for (Polygon s : shapes) {
            if (s == null) {
                continue;
            }
            sum += s.getArea();
        }
        return sum;
    }

    public Polygon largest(Polygon[] shapes) {
        double big = 0;
        Polygon ans = shapes[0];
        for (Polygon s : shapes) {
            if (s == null) {
                continue;
            }
            if (s.getArea() > big) {
                ans = s;
            }
            big = Math.max(big, s.getArea());
        }
        return ans;
    }

    public String describeAll(Polygon[] shapes) {
        String ans = "";
        for (Polygon s : shapes) {
            if (s == null) {
                continue;
            }
            ans += s.toString();
            ans += "\n";
        }
        return ans;
    }

    public void scaleAll(Scalable[] items, double factor) {
        for (Scalable s : items) {
            if (s == null) {
                continue;
            }
            s.scale(factor);
        }
    }

    public void scaleScalableShapes(Polygon[] shapes, double factor) {
        for (Polygon s : shapes) {
            if (s == null) {
                continue;
            }
            if (s instanceof Scalable) {
                ((Scalable) s).scale(factor);
            }
        }
    }

    public int countLargerThan(Polygon[] shapes, double area) {
        int cnt = 0;
        for (Polygon s : shapes) {
            if (s == null) {
                continue;
            }
            if (s.getArea() > area) {
                cnt++;
            }
        }
        return cnt;
    }
}
