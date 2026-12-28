// Practical 17: Demonstrate dynamic method dispatch
class Shape {
    void draw() {
        System.out.println("Drawing a generic shape");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle extends Shape {
    void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

public class p17 {
    public static void main(String[] args) {
        Shape s;

        s = new Shape();
        s.draw();

        s = new Circle();
        s.draw();

        s = new Rectangle();
        s.draw();
    }
}
