package OOPs.lecture3.polymorphism;

public class Main {
    public static void main(String[] args) {
        Shapes shape = new Shapes();
        Circles circle = new Circles();
        Square square = new Square();
//        shape.area();
//        circle.area();
//        square.area();
        Shapes obj = new Triangle();
        Circles obj1 = new Circles();
        obj1.greeting();
    }
}
