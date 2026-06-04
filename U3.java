class Vehicle {
    private String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    String getBrand() {
        return brand;
    }

    void display() {
        System.out.println("Vehicle");
    }
}

class Car extends Vehicle {
    static String showroom = "ABC Motors";

    Car(String brand) {
        super(brand);
    }

    void display() {
        System.out.println(getBrand() + " " + showroom);
    }
}

public class U3 {
    public static void main(String[] args) {
        Vehicle v = new Car("Hyundai");
        v.display();
    }
}