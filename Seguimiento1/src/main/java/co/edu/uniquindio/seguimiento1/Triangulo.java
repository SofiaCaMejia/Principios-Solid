package co.edu.uniquindio.seguimiento1;

public class Triangulo implements Shape {
   private  final double base;
   private final double height;

   public Triangulo(double base, double height) {
       this.base = base;
       this.height = height;
   }

   @Override
    public double getArea() {
       return base*height;
   }
   public double getBase() {
       return base;
   }
   public double getHeight() {
       return height;
   }

}
