public class Beverage extends MenuItems {

    public Beverage(String name, double price) {
        super(name, price);
    }
    @Override
    public void showitem() {
        System.out.println("Drink: " + name + " | Price: Rs " + price);
    }
}