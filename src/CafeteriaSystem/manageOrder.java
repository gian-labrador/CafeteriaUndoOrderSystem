
package CafeteriaSystem;

public class manageOrder {

    private orderArray orders;
    private undoStack history;
    private OrderItem[] menu;
    private int menuCount;

    public manageOrder() {
        orders = new orderArray();
        history = new undoStack();
        menu = new OrderItem[100];
        menuCount = 0;
        loadMenu();
        sortMenu();
    }

    private void loadMenu() {
        // Food
        addMenuItem(new FoodItem("Rice", 15.00));
        addMenuItem(new FoodItem("Fried Chicken", 45.00));
        addMenuItem(new FoodItem("Adobo", 30.00));
        addMenuItem(new FoodItem("Pancit Bihon", 25.00));
        addMenuItem(new FoodItem("Lumpia", 10.00));
        addMenuItem(new FoodItem("Hotdog", 10.00));
        addMenuItem(new FoodItem("Nuggets", 15.00));
        addMenuItem(new FoodItem("Egg", 10.00));
        addMenuItem(new FoodItem("Sisig", 35.00));
        addMenuItem(new FoodItem("Siomai", 20.00));
        addMenuItem(new FoodItem("Burger", 30.00));
        // Drinks
        addMenuItem(new DrinkItem("Buko Juice", 25.00));
        addMenuItem(new DrinkItem("Buko Pandan", 10.00));
        addMenuItem(new DrinkItem("Gulaman Drink", 15.00));
        addMenuItem(new DrinkItem("Juicy Lemon", 25.00));
        addMenuItem(new DrinkItem("Coca Cola", 25.00));
        addMenuItem(new DrinkItem("Pineapple Juice", 25.00));
        addMenuItem(new DrinkItem("Lemonade", 25.00));
        addMenuItem(new DrinkItem("Chuckie", 20.00));
        addMenuItem(new DrinkItem("Minute Maid", 20.00));
        addMenuItem(new DrinkItem("Mango Shake", 20.00));
        addMenuItem(new DrinkItem("Water", 10.00));
    }

    private void addMenuItem(OrderItem item) {
        if (menuCount < menu.length) {
            menu[menuCount++] = item;
        }
    }

    // Bubble sort (alphabetical)
    public void sortMenu() {
        for (int i = 0; i < menuCount - 1; i++) {
            for (int j = 0; j < menuCount - i - 1; j++) {
                if (menu[j].getName().compareToIgnoreCase(menu[j + 1].getName()) > 0) {
                    OrderItem temp = menu[j];
                    menu[j] = menu[j + 1];
                    menu[j + 1] = temp;
                }
            }
        }
    }

    public OrderItem getMenuItem(int index) {
        if (index < 0 || index >= menuCount) return null;
        return menu[index];
    }

    public int getMenuCount() { return menuCount; }

    public int searchMenu(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return -1;
        String key = keyword.trim().toLowerCase();
        for (int i = 0; i < menuCount; i++) {
            if (menu[i].getName().toLowerCase().contains(key)) return i;
        }
        return -1;
    }

    // ADD: stores the item and records an undo action
    public boolean addOrder(OrderItem item) {
        if (item == null || orders.isFull()) return false;
        history.push(new UndoAction("ADD", item, orders.size()));
        orders.add(item);
        return true;
    }

    public boolean removeOrder(int index) {
        if (index < 0 || index >= orders.size()) return false;
        OrderItem item = orders.get(index);
        history.push(new UndoAction("REMOVE", item, index));
        orders.removeAt(index);
        return true;
    }

    // UNDO: ADD -> remove it again, REMOVE -> put it back at its old position
    public boolean undo() {
        if (history.isEmpty()) return false;
        UndoAction action = history.pop();
        if (action.getActionType().equals("ADD")) {
            orders.removeAt(action.getIndex());
        } else if (action.getActionType().equals("REMOVE")) {
            orders.insertAt(action.getIndex(), action.getItem());
        }
        return true;
    }

    public int searchOrder(String keyword) { return orders.search(keyword); }
    public OrderItem getOrder(int index)   { return orders.get(index); }
    public int getOrderCount()             { return orders.size(); }
    public double getTotal()               { return orders.getTotal(); }
    public UndoAction getLastAction()      { return history.peek(); }
    
}
