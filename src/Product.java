import java.math.BigDecimal;

public class Product {
    private int id;
    private String name;
    private String description;
    private BigDecimal price;
    private int stockQuantity;
    private String sku;

    // Product class
    public Product(int id, String name, String description, BigDecimal price, int stockQuantity, String sku) {
        // Validation
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be blank");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Product description cannot be blank");
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }

        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Product stock quantity cannot be negative");
        }

        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("Product sku cannot be blank");
        }

        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.sku = sku;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be blank");
        } else {
            this.name = name;
        }
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Product description cannot be blank");
        } else {
            this.description = description;
        }
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price must be non-null and non-negative");
        } else {
            this.price = price;
        }
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("Product sku cannot be blank");
        } else {
            this.sku = sku;
        }
    }

    // Methods
    public void addStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Product stock quantity cannot be negative");
        } else {
            this.stockQuantity += amount;
        }
    }

    public void removeStock(int amount) {
        if(amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        if (amount > this.stockQuantity) {
            throw new IllegalArgumentException("Not enough stock available");
        } else {
            this.stockQuantity -= amount;
        }


    }
}
