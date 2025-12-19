package models;

public class Point {


    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // distance from this point to another point
    public double distance(Point dest) {
        double dx = this.x - dest.x;
        double dy = this.y - dest.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
    // constructor having both parameters

    // distance(Point dest) - distance from current point to the dest point

    // toString
