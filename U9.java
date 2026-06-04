class Patient {
    private String name;
    static String hospital = "GH";

    Patient(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    void bill() {
        System.out.println("General Bill");
    }
}

class InPatient extends Patient {
    InPatient(String name) {
        super(name);
    }

    void bill() {
        System.out.println("InPatient Bill");
    }
}

public class U9 {
    public static void main(String[] args) {
        Patient p = new InPatient("Arun");
        p.bill();
    }
}