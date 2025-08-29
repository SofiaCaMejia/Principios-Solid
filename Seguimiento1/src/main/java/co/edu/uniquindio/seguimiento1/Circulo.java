package co.edu.uniquindio.seguimiento1;

public class Circulo implements Shape {
    private final double radius;

    public Circulo(double radius) {
        this.radius = radius;
    }
    @Override
    public  double getArea() {
        return Math.PI * radius * radius;
    }

    public double getRadius() { return radius; }
}