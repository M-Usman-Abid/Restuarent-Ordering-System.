import javax.swing.*;
import java.awt.Font;
public class RestaurantGUI extends JFrame {

    private Restaurant restaurant;
    private Order order;

    private JLabel lblCustomerInfo;
    private JLabel lblCustomerName;
    private JLabel lblItem;
    private JLabel lblQuantity;
    private JLabel lblTotalBill;

    private JTextField txtCustomerName;
    private JTextField txtQuantity;

    private JComboBox<String> comboItems;

    private JButton btnClear;
    private JButton btnAddItem;
    private JButton btnGenerateBill;

    private JTextArea txtOrderArea;

    public RestaurantGUI() {

        restaurant = new Restaurant();
        order = new Order();

        setTitle("Restaurant Ordering System");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        lblCustomerName = new JLabel("Customer Name:");
        lblCustomerName.setBounds(20, 20, 120, 25);
        add(lblCustomerName);

        txtCustomerName = new JTextField();
        txtCustomerName.setBounds(150, 20, 150, 25);
        add(txtCustomerName);

        lblItem = new JLabel("Select Menu Items:");
        lblItem.setBounds(20, 60, 120, 25);
        add(lblItem);

        String[] items = {
                "Chicken Supreme Pizza -- Rs. 1200",
                "Cheese Pepperoni Pizza -- Rs. 1400",
                "Zinger Burger -- Rs. 500",
                "Beef Burger -- Rs. 700",
                "Pepsi -- Rs. 150",
                "7UP -- Rs. 150"
        };
        comboItems = new JComboBox<>(items);
        comboItems.setBounds(150, 60, 230, 25);
        add(comboItems);

        lblQuantity = new JLabel("Quantity:");
        lblQuantity.setBounds(20, 100, 120, 25);
        add(lblQuantity);

        txtQuantity = new JTextField();
        txtQuantity.setBounds(150, 100, 150, 25);
        add(txtQuantity);

        btnAddItem = new JButton("Add Item");
        btnAddItem.setBounds(150, 140, 120, 30);
        add(btnAddItem);

        btnClear = new JButton("Clear");
        btnClear.setBounds(178, 425, 120, 30);
        add(btnClear);
        
        txtOrderArea = new JTextArea();
        txtOrderArea.setBounds(20, 190, 440, 150);
        txtOrderArea.setFont(new Font("Arial",Font.BOLD,14));
        add(txtOrderArea);
        txtOrderArea.setEditable(false);

        btnGenerateBill = new JButton("Generate Bill");
        btnGenerateBill.setBounds(160, 360, 150, 30);
        add(btnGenerateBill);

        lblCustomerInfo = new JLabel("Customer: ");
        lblCustomerInfo.setBounds(20, 390, 300, 25);
        add(lblCustomerInfo);
        
        lblTotalBill = new JLabel("Total Bill: Rs 0");
        lblTotalBill.setBounds(20, 410, 300, 25);
        add(lblTotalBill);

        // ================= EVENT HANDLING =================
        btnClear.addActionListener(e -> {

        order = new Order();
        txtOrderArea.setText("");
        txtCustomerName.setText("");
        txtQuantity.setText("");
        lblCustomerInfo.setText("Customer: ");
        lblTotalBill.setText("Total Bill: Rs 0");
});
        btnAddItem.addActionListener(e -> {
            try {
                int index = comboItems.getSelectedIndex();

                int quantity = Integer.parseInt(txtQuantity.getText());

                MenuItems item = restaurant.getItem(index);

                order.addItem(item, quantity);

                txtOrderArea.append(item.getName() + " x " + quantity + "\n");

                txtQuantity.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Please enter a valid number for quantity");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null,
                        ex.getMessage());
            }
        });

        btnGenerateBill.addActionListener(e -> {
        try{
        String customerName = txtCustomerName.getText().trim();
        if(customerName.isEmpty()){
            throw new Exception("Please Enter Customer Name.");
        }
        for(int i = 0; i < customerName.length(); i++) {
            char ch=customerName.charAt(i);
            if(!Character.isLetter(ch) && ch != ' ') {
                throw new Exception(
                        "Customer name should contain alphabets only");
            }}
        Customer customer = new Customer(customerName);
        double total = order.calculateBill();
        lblCustomerInfo.setText("Customer: " + customer.getName());
        lblTotalBill.setText("Total Bill: Rs " + total);
    }    catch(Exception ex){
            JOptionPane.showMessageDialog(null,ex.getMessage());
}
});
        setLocationRelativeTo(null);
        setVisible(true);
    }
}