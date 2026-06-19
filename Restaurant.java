public class Restaurant {
    private MenuItems[] menu;
    private int menuCount;

    public Restaurant() {
        menu = new MenuItems[10];
        menuCount = 0;

        menu[menuCount] = new Pizza("Chicken Supreme Pizza", 1200);
        menuCount++;
        menu[menuCount] = new Pizza("Cheese Pepperoni Pizza", 1400);
        menuCount++;
        menu[menuCount] = new Burger("Zinger Burger", 500);
        menuCount++;
        menu[menuCount] = new Burger("Beef Burger", 700);
        menuCount++;
        menu[menuCount] = new Beverage("Pepsi", 150);
        menuCount++;
        menu[menuCount] = new Beverage("7UP", 150);
        menuCount++;
    }
    // Get Selected Item
    public MenuItems getItem(int index) {
        if (index < 0 || index >= menuCount) {
            throw new IndexOutOfBoundsException("Invalid Menu Selection");
        }
        return menu[index];
    }
}