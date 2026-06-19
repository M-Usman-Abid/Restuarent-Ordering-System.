public class Burger extends MenuItems {
    public Burger(String name, double price) {
        super(name, price);
    }
    @Override
    public void showitem() {
        System.out.println("Burger: " + name + " | Price: Rs " + price);
    }
}
