public class Pizza extends MenuItems {
    
    public Pizza(String name, double price) {
        super(name, price);
    }
    @Override
    public void showitem() {
        System.out.println("Pizza: " + name + " | Price: Rs " + price);
    }
}
