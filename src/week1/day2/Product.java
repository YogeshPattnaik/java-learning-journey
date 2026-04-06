package week1.day2;

public class Product {
    private int id;
    private String name;
    private String description;
    private double price;
    private boolean isAvailable;
    private int stock;
    private String category;

    public Product(int id, String name, double price, String category, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.isAvailable = true;
        this.stock = stock;
        this.category = category;
        this.description = "";
    }

    // Getter
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public int getStock() {
        return stock;
    }
    public String getCategory() {
        return category;
    }
    public String getDescription() {
        return description;
    }

    // Setter
    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.price = price;
    }

    // Buisness Methods
    public boolean isInStock() {
        return stock > 0;
    }

    public void addStock(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
        stock += quantity;
        System.out.println("Stock increased by " + quantity + " New stock: " + stock);
    }

    public boolean sell(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
        if (quantity > stock) return false;
        stock -= quantity;
        System.out.println("Stock decreased by " + quantity + " New stock: " + stock);
        return true;
    }

    public double getTotalValue() {
        return price * stock;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", isAvailable=" + isAvailable +
                ", stock=" + stock +
                ", category='" + category + '\'' +
                ", description='" + description + '\'' +
                '}';
    }

}
