import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class jdbc1 {
    public static void main(String[] args) throws Exception {

        String url = "jdbc:mysql://localhost:3306/jfsjd00002";
        String username = "root";
        String password = "Ramesh@7019";

        Connection conn = DriverManager.getConnection(url, username, password);

        PreparedStatement st = conn.prepareStatement("select * from learner");

        ResultSet rs = st.executeQuery();

        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " " +
                            rs.getString("name") + " " +
                            rs.getInt("age"));
        }

        rs.close();
        st.close();
        conn.close();
    }
}