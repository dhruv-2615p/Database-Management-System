import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Assignment6 {
    private static void JDBCexample(String userId, String password) {
        try (
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lab", userId, password);
                Statement stmnt = conn.createStatement();
            ) {

            try {
                stmnt.executeQuery("select c_name from customers order by c_num, rating;");
                System.out.println("Query 1: ");

                while (stmnt.getResultSet().next()) {
                    System.out.println(stmnt.getResultSet().getString(1));
                }
                System.out.println();

                ResultSet rs2 = stmnt.executeQuery("select * from orders where order_date < '2024-01-01' and amt > 1500;");
                System.out.println("Query 2: \n");

                // System.err.println("No of columns: " + rs2.getMetaData().getColumnCount());

                while (rs2.next()) {
                    System.out.println(rs2.getString(1) + " " + rs2.getString(2) + " " + rs2.getString(3) + " " + rs2.getString(4) + " " + rs2.getString(5));
                }
                System.out.println();

                System.out.println("Query 3: \n");
                int no = stmnt.executeUpdate("update sales_people set comm = 0.25 where city = 'London';");
                System.out.println("Number of updared rows " + no);

                ResultSet rs3 = stmnt.executeQuery("select * from sales_people;");
                while (rs3.next()) {
                    System.out.println(rs3.getString(1) + " " + rs3.getString(2) + " " + rs3.getString(3) + " " + rs3.getString(4));
                }
                System.out.println();

                System.out.println("Query 4: \n");
                int no2 = stmnt.executeUpdate("delete from orders where amt = null;");
                System.out.println("Number of deleted rows " + no2);

                ResultSet rs4 = stmnt.executeQuery("select c_name from customers where c_name like 'T%';");
                System.out.println("Query 5: \n");
                while (rs4.next()) {
                    System.out.println(rs4.getString(1));
                }
                System.out.println();
                
            } catch (SQLException e) {
                System.out.println("Cound not insert tuple. " + e);
            }
        } catch (SQLException e) {
            System.out.println("Exception: " + e);
        }
    }

    public static void main(String[] args) {
        // System.out.println("Hello");
        JDBCexample("dhruv", "dhruv2615");
    }
}