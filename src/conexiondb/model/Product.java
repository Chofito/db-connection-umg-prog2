package conexiondb.model;

public class Product {
    private int productId;
    private String name;
    private double price;
    private char active;

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public char getActive() { return active; }

    public void setProductId(int productId) { this.productId = productId; }
    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setActive(char active) { this.active = active; }
}
