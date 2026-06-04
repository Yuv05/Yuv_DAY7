class Employee {
    private String name;
    static String company = "ABC Ltd";

    Employee(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    void show() {
        System.out.println(name);
    }
}

class Manager extends Employee {
    Manager(String name) {
        super(name);
    }

    void show() {
        System.out.println("Manager: " + getName() + " " + company);
    }
}

public class U2 {
    public static void main(String[] args) {
        Employee e = new Manager("Ravi");
        e.show();
    }
}