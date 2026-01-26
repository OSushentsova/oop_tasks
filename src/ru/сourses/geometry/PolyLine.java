package ru.сourses.geometry;

import java.util.Arrays;

public class PolyLine {

    protected Point[] points;

    public PolyLine(Point... points) {
        this.points = points != null ? points : new Point[0];
    }

    // Исправленный length()
    public double length() {
        double sum = 0;
        for (int i = 1; i < points.length; i++) {
            double dx = points[i].getX() - points[i-1].getX();
            double dy = points[i].getY() - points[i-1].getY();
            sum += Math.sqrt(dx * dx + dy * dy);
        }
        return sum;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PolyLine)) return false;
        PolyLine other = (PolyLine) obj;
        return Arrays.equals(points, other.points);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(points);
    }
}

