import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class jdbc2 {
    public static void main(String[] args) throws Exception {

        String url = "jdbc:mysql://localhost:3306/jfsjd00002";
        String username = "root";
        String password = "Ramesh@7019";

        Connection conn = DriverManager.getConnection(url, username, password);

        PreparedStatement st = conn.prepareStatement("select * from learner where id=?");

        st.setInt(1, 1); // Fetch learner with id = 1

        ResultSet rs = st.executeQuery();

        if (rs.next()) {
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Age: " + rs.getInt("age"));
        } else {
            System.out.println("Record not found");
        }

        rs.close();
        st.close();
        conn.close();
    }
}