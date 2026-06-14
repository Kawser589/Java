public class Product {
    private String productId;
    private String productName;
    private String category;
    private double price;
    private int availableQuantity;
    private int soldQuantity;

    public Product() {
    }

    public Product(String productId, String productName) {
        this.productId = productId;
        this.productName = productName;
    }

    public Product(String productId, String productName, String category, double price, int availableQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public int getSoldQuantity() {
        return soldQuantity;
    }

    public void setSoldQuantity(int soldQuantity) {
        this.soldQuantity = soldQuantity;
    }

    public void addQuantity(int amount) {
        this.availableQuantity += amount;
    }

    public void sold(int quantity) {
        if (availableQuantity >= quantity) {
            this.availableQuantity -= quantity;
            this.soldQuantity += quantity;
        } else {
            System.out.println("Not enough stock available.");
        }
    }

    public boolean available(int amount) {
        return availableQuantity >= amount;
    }

    public void stockCheck() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Available Quantity: " + availableQuantity);
        System.out.println("Sold Quantity: " + soldQuantity);
    }
}