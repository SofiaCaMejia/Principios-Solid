package co.edu.uniquindio.seguimiento1;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Rectangulo(5, 4),
                new Circulo(3),
                new Rectangulo(6,2)
        };
        AreaCalculator calculator = new AreaCalculator();
        double totalArea =  calculator.sum(shapes);
        System.out.println("Total area: " + totalArea);

    }
}
