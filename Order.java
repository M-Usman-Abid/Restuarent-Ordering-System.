public class Order implements Orderable {
    private MenuItems[] items;
    private int[] quantities;
    private int itemCount;
    // Constructor
    public Order() {
        items = new MenuItems[20];
        quantities = new int[20];
        itemCount = 0;
    }
    // Add Item
    public void addItem(MenuItems item, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero");
        }
        items[itemCount] = item;
        quantities[itemCount] = quantity;
        itemCount++;
    }
    // Calculate Bill
    public double calculateBill() {
        double total = 0;

        for (int i = 0; i < itemCount; i++) {
            total = total + (items[i].getPrice() * quantities[i]);
        }
        return total;
    }
    // Display Order
    public String showOrder() {
        String text = "";
        for (int i = 0; i < itemCount; i++) {
            text = text + items[i].getName() + " x " + quantities[i] + "\n";
        }
        return text;
    }
    @Override
    public void placeOrder() {
        System.out.println("Order placed successfully.");
    }
    @Override
    public void cancelOrder() {
        itemCount = 0;
        System.out.println("Order cancelled.");
    }
}
