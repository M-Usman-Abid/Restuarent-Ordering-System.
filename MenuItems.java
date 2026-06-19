public abstract class MenuItems {
    protected String name;
    protected double price;
    // Constructor
    public MenuItems(String name, double price) {
        this.name = name;
        this.price = price;
    }
    // Getters
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    // Abstract Method
    public abstract void showitem();
}
