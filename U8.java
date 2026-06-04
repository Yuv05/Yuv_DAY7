class Ticket {
    protected int seats;
    static String theatre = "PVR";

    Ticket(int seats) {
        this.seats = seats;
    }

    double fare() {
        return seats * 100;
    }
}

class MovieTicket extends Ticket {
    MovieTicket(int seats) {
        super(seats);
    }

    double fare() {
        return seats * 150;
    }
}

public class U8 {
    public static void main(String[] args) {
        Ticket t = new MovieTicket(2);
        System.out.println("Fare = " + t.fare());
    }
}