package svinstvo.gravity;

public class Vector {
    private double x;
    private double y;

    public void add(Vector v) {
        this.x += v.getX();
        this.y += v.getY();
    }

    public void subtract(Vector v) {
        this.x -= v.getX();
        this.y -= v.getY();
    }

    public void scalarMultiply(double s) {
        this.x *= s;
        this.y *= s;
    }

    public void dotProduct(Vector v) {
        this.x *= v.getX();
        this.y *= v.getY();
    }

    public void normalize() {
        double magnitude = this.getMagnitude();
        if (magnitude != 0) {
            this.scalarMultiply(1/magnitude);
        }
    }

    public double getMagnitude() {
        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }

    public Vector() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public Vector(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {return x;}
    public double getY() {return y;}
    public void setX(double newX) {this.x = newX;}
    public void setY(double newY) {this.y = newY;}
}
