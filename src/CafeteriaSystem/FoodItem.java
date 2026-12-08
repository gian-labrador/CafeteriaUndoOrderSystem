
package CafeteriaSystem;

public class FoodItem extends OrderItem{
    
    public FoodItem(String name, double price) {
        super(name, price);
    }

    public String getCategory() {
        return "Food";
    }

    public String getPreparationNote() {
        return "Prepare food order.";
    }
}
