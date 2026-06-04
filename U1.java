class Person {
    private String name;

    Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Student extends Person {
    static String college = "SMVEC";

    Student(String name) {
        super(name);
    }

    void display() {
        System.out.println(getName() + " " + college);
    }
}

public class U1 {
    public static void main(String[] args) {
        Person p = new Student("Yuvaasree");
        ((Student)p).display();
    }
}