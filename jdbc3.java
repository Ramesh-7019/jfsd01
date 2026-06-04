import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbc3 {
    public static void main(String[] args) throws Exception {

        String url = "jdbc:mysql://localhost:3306/jfsjd00002";
        String username = "root";
        String password = "Ramesh@7019";

        Connection conn = DriverManager.getConnection(url, username, password);

        PreparedStatement st = conn.prepareStatement("insert into learner(name,age) values(?,?)");

        st.setString(1, "Ramesh");
        st.setInt(2, 21);

        int n = st.executeUpdate();

        System.out.println(n + " record inserted successfully");

        st.close();
        conn.close();
    }
}