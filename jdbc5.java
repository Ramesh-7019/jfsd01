import java.sql.*;

public class jdbc5 {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/jfsjd00002";
        String username = "root";
        String password = "Ramesh@7019";

        String sql = "delete from learner where id=?";

        Connection conn = DriverManager.getConnection(url, username, password);
        PreparedStatement st = conn.prepareStatement(sql);

        st.setInt(1, 5);

        int n = st.executeUpdate();

        System.out.println(n + " row(s) deleted successfully!");

        st.close();
        conn.close();
    }
}