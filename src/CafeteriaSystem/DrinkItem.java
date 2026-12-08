
package CafeteriaSystem;

public class DrinkItem extends OrderItem{
    
    public DrinkItem(String name, double price) {
        super(name, price);
    }

    public String getCategory() {
        return "Drink";
    }

    public String getPreparationNote() {
        return "Prepare drink order.";
    }
}
