package co.edu.uniquindio.seguimiento1;

public class Rectangulo implements Shape {
    private final double width;
    private final double height;

    public Rectangulo(double width, double height) {
        this.width = width;
        this.height = height;
    }
    @Override
    public double getArea(){
        return width * height;
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }
}
