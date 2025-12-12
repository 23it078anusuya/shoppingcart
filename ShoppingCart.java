package project1;
import java.sql.Connection;
import java.util.Scanner;
import java.sql.*;


public class ShoppingCart {
	
	static Connection con = DBConnection.getConnection();
    static Scanner sc = new Scanner(System.in);

    public static void viewProducts() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products");

            System.out.println("\n--- Available Products ---");
            while(rs.next()) {
                System.out.println(rs.getInt("id") + " - " +
                    rs.getString("name") + " - Rs." + rs.getDouble("price"));
            }
        } catch(Exception e) {
            System.out.println(e);
        }
    }

    public static void addToCart() {
        try {
            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            
            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();
            
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM products WHERE id=?"
            );
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()) {
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                double total = qty * price;
                
                PreparedStatement ps2 = con.prepareStatement(
                    "INSERT INTO ordersss"
                    + "(product_id, quantity, total) VALUES (?, ?, ?)"
                );
                ps2.setInt(1, id);
                ps2.setInt(2, qty);
                ps2.setDouble(3, total);
                ps2.executeUpdate();
                
                System.out.println("\nProduct Added to Cart: " + name);
                System.out.println("Total Amount: Rs." + total);
            } else {
                System.out.println("Invalid Product ID!");
            }
        } catch(Exception e) {
            System.out.println(e);
        }
    }

    public static void viewOrders() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                "SELECT o.order_id, p.name, o.quantity, o.total, o.order_date "
                + "FROM orders o INNER JOIN products p ON o.product_id = p.id"
            );

            System.out.println("\n--- Your Orders ---");
            while(rs.next()) {
                System.out.println(
                    "Order ID: " + rs.getInt("order_id") +
                    " | Product: " + rs.getString("name") +
                    " | Qty: " + rs.getInt("quantity") +
                    " | Total: Rs." + rs.getDouble("total") +
                    " | Date: " + rs.getTimestamp("order_date")
                );
            }
        } catch(Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        
        while(true) {
            System.out.println("\n--- ONLINE SHOPPING CART ---");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Orders");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            
            switch(ch) {
                case 1: viewProducts(); break;
                case 2: addToCart(); break;
                case 3: viewOrders(); break;
                case 4: System.out.println("Thank you!"); System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }
	
	
	
}
