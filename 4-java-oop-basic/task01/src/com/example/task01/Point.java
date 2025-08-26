package com.example.task01;

/**
 * Класс точки на плоскости
 */
public class Point {
    int x;
    int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    void print() {
        System.out.println(this);
    }

    public void flip() {
        int temp = this.x * -1;
        this.x = this.y * -1;
        this.y = temp;
    }

    public double distance(Point point) {
        return Math.sqrt((Math.pow((point.x - this.x), 2) + Math.pow((point.y - this.y), 2)));
    }

    @Override
    public String toString() {
        return "Point(" + x + ", y=" + y + ")";
    }
}
