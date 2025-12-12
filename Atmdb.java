package project3;
import java.sql.*;
import java.util.Scanner;

public class Atmdb {
	static Connection con = DBConnection.getConnection();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            System.out.print("Enter Account Number: ");
            int acc = sc.nextInt();

            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            // Login Query
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM accounts WHERE acc_no=? AND pin=?"
            );
            ps.setInt(1, acc);
            ps.setInt(2, pin);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Invalid Account Number or PIN!");
                return;
            }

            System.out.println("\nLogin Successful!");

            while (true) {
                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:  // Check Balance
                        PreparedStatement bal = con.prepareStatement(
                                "SELECT balance FROM accounts WHERE acc_no=?");
                        bal.setInt(1, acc);
                        ResultSet r1 = bal.executeQuery();
                        if (r1.next()) {
                            System.out.println("Current Balance: Rs. " + r1.getDouble(1));
                        }
                        break;

                    case 2:  // Deposit
                        System.out.print("Enter amount to deposit: ");
                        double dep = sc.nextDouble();

                        PreparedStatement d = con.prepareStatement(
                                "UPDATE accounts SET balance = balance + ? WHERE acc_no=?");
                        d.setDouble(1, dep);
                        d.setInt(2, acc);
                        d.executeUpdate();

                        System.out.println("Amount Deposited Successfully!");
                        break;

                    case 3:  // Withdraw
                        System.out.print("Enter amount to withdraw: ");
                        double w = sc.nextDouble();

                        // Check balance first
                        PreparedStatement chk = con.prepareStatement(
                                "SELECT balance FROM accounts WHERE acc_no=?");
                        chk.setInt(1, acc);

                        ResultSet r2 = chk.executeQuery();
                        r2.next();
                        double balAmount = r2.getDouble(1);

                        if (w > balAmount) {
                            System.out.println("Insufficient Balance!");
                        } else {
                            PreparedStatement wd = con.prepareStatement(
                                    "UPDATE accounts SET balance = balance - ? WHERE acc_no=?");
                            wd.setDouble(1, w);
                            wd.setInt(2, acc);
                            wd.executeUpdate();

                            System.out.println("Withdrawal Successful!");
                        }
                        break;

                    case 4:  // Exit
                        System.out.println("Thank you for using our ATM!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");
                }
            }

            
        } catch (Exception e) {
            System.out.println(e);
        }
    }


}
