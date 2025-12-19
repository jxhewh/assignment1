package models;

import java.util.ArrayList;

public class Shape {

    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point p) {
        points.add(p);
    }

    // perimeter of the shape
    public double calculatePerimeter() {
        double perimeter = 0;

        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            perimeter += current.distance(next);
        }

        return perimeter;
    }

    // longest side
    public double getLongestSide() {
        double max = 0;

        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            double dist = current.distance(next);

            if (dist > max) {
                max = dist;
            }
        }

        return max;
    }

    // average side length
    public double getAverageSide() {
        return calculatePerimeter() / points.size();
    }
}