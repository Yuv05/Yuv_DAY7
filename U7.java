class Product {
    protected double price;
    static double GST = 18;

    Product(double price) {
        this.price = price;
    }

    double calculatePrice() {
        return price + (price * GST / 100);
    }
}

class DiscountedProduct extends Product {
    DiscountedProduct(double price) {
        super(price);
    }

    double calculatePrice() {
        return super.calculatePrice() - 100;
    }
}

public class U7 {
    public static void main(String[] args) {
        Product p = new DiscountedProduct(1000);
        System.out.println(p.calculatePrice());
    }
}