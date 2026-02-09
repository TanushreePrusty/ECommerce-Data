import java.sql.*;
import java.util.Scanner;

public class EcommerceCallableDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // 1️⃣ Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/forjdbc",
                    "root",
                    "#pradeepjhili1907"
            );

            int choice;

            do {
                System.out.println("\n===== E-Commerce Menu =====");
                System.out.println("1. Number of Orders");
                System.out.println("2. Number of Customers");
                System.out.println("3. Who Ordered Which Product");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        CallableStatement cs1 =
                                con.prepareCall("{call totalOrders(?)}");

                        cs1.registerOutParameter(1, Types.INTEGER);
                        cs1.execute();

                        System.out.println(
                                "Total Orders = " + cs1.getInt(1)
                        );
                        break;

                    case 2:
                        CallableStatement cs2 =
                                con.prepareCall("{call totalCustomers(?)}");

                        cs2.registerOutParameter(1, Types.INTEGER);
                        cs2.execute();

                        System.out.println(
                                "Total Customers = " + cs2.getInt(1)
                        );
                        break;

                    case 3:
                        CallableStatement cs3 =
                                con.prepareCall("{call whoOrderedProduct()}");

                        ResultSet rs = cs3.executeQuery();

                        System.out.println("\nCustomer  |  Product");
                        System.out.println("----------------------");

                        while (rs.next()) {
                            System.out.println(
                                    rs.getString("customer_name") + "  |  " +
                                            rs.getString("product_name")
                            );
                        }
                        break;

                    case 4:
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } while (choice != 4);

            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

