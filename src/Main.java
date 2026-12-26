import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        try {
            Product product = new Product(
                    1,
                    "Gaming Mouse",
                    "Wireless gaming mouse",
                    new BigDecimal("499.90"),
                    10,
                    "MOUSE-001"
            );

            System.out.println("The product was added successfully");
            System.out.println("The product name is: " + product.getName());
            System.out.println("The product price is: " + product.getPrice());
        } catch (IllegalArgumentException e) {
            System.out.println("The following error occurred: " + e.getMessage());
        }
    }
}