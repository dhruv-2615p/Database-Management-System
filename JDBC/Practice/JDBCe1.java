import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** To run file use java -cp ".;lib\mysql-connector-j-9.2.0.jar" JDBCe1 */

public class JDBCe1 {

    private static void JDBCexample(String userId, String password) {
        try (
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db", userId, password);
                Statement stmnt = conn.createStatement();
            ) {

            try {
                stmnt.executeUpdate("delete from student where ID = '143'");
                System.out.println(stmnt.getUpdateCount() + " rows deleted");
                stmnt.executeUpdate("insert into student values('143', 'Dhruv', 'Comp. Sci.', 400)");
                System.out.println(stmnt.getUpdateCount() + " rows inserted");
            } catch (SQLException e) {
                System.out.println("Cound not insert tuple. " + e);
            }
            // ResultSet rest = stmnt
            // .executeQuery("select dept_name, avg(salary) " + "from instructor" + " group
            // by dept_name");

            // ResultSetMetaData rsmd = rest.getMetaData();

            // for (int i = 1; i <= rsmd.getColumnCount(); i++) {
            // System.out.println(rsmd.getColumnName(i) + " " + rsmd.getColumnTypeName(i));
            // }

            DatabaseMetaData dbmd = conn.getMetaData();
            ResultSet rs = dbmd.getColumns(null, "db", "student", "%");
            // dbmd.getTables(password, userId, password, null); // give info about tables
            // in db
            // dbmd.getPrimaryKeys(password, userId, password); // info about primary key
            // dbmd.getCrossReference(password, password, password, password, userId,
            // password); // give info about foreign key
            // Blob b = rs.getBlob(0); // Cloab c = rs.getClob(ColumnIndex);
            // to featch data b.getBytes() and c.getSubString()

            while (rs.next()) {
                System.out.println(rs.getString("Column_Name") + " " + rs.getString("Type_Name"));
            }

            // while (rest.next()) {
            // System.out.println(rest.getString("dept_name") + " " + rest.getFloat(2));
            // }

        } catch (SQLException e) {
            System.out.println("Exception: " + e);
        }
    }

    public static void main(String[] args) {
        System.out.println("Hello");
        JDBCexample("dhruv", "dhruv2615");
    }
}