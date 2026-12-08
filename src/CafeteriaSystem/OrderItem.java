
package CafeteriaSystem;

public abstract class OrderItem {
    
    private final String name;
    private final double price;

    public OrderItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    public String getName()  { return name; }
    public double getPrice() { return price; }

    public abstract String getCategory();
    public abstract String getPreparationNote();

    public String getDisplayText() {
        return String.format("%s - ₱%.2f", name, price);
    }
}
