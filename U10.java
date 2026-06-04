class Course {
    private String name;
    static String platform = "NPTEL";

    Course(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    void info() {
        System.out.println(name);
    }
}

class OnlineCourse extends Course {
    OnlineCourse(String name) {
        super(name);
    }

    void info() {
        System.out.println(getName() + " " + platform);
    }
}

public class U10 {
    public static void main(String[] args) {
        Course c = new OnlineCourse("Java Programming");
        c.info();
    }
}