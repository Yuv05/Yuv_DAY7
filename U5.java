class Shape {
    void area() {
        System.out.println("Area");
    }
}

class Circle extends Shape {
    double r;

    Circle(double r) {
        this.r = r;
    }

    void area() {
        System.out.println("Area = " + (3.14 * r * r));
    }
}

public class U5 {
    public static void main(String[] args) {
        Shape s = new Circle(5);
        s.area();
    }
}