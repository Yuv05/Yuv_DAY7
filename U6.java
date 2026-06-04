class Book {
    private String title;
    static String library = "Central Library";

    Book(String title) {
        this.title = title;
    }

    String getTitle() {
        return title;
    }

    void display() {
        System.out.println(title);
    }
}

class EBook extends Book {
    EBook(String title) {
        super(title);
    }

    void display() {
        System.out.println(getTitle() + " " + library);
    }
}

public class U6 {
    public static void main(String[] args) {
        Book b = new EBook("Java");
        b.display();
    }
}