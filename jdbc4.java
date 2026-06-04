import java.sql.*;

public class jdbc4 {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/jfsjd00002";
        String username = "root";
        String password = "Ramesh@7019";

        String sql = "update learner set name=?,age=? where id=?";

        Connection conn = DriverManager.getConnection(url, username, password);
        PreparedStatement st = conn.prepareStatement(sql);

        st.setString(1, "krishna");
        st.setInt(2, 35);
        st.setInt(3, 1);
        st.executeUpdate();
        System.out.println("Data updated successfully!");

        PreparedStatement st1 = conn.prepareStatement("select * from learner where id=?");
        st1.setInt(1, 1);
        ResultSet rs = st1.executeQuery();

        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " " +
                            rs.getString("name") + " " +
                            rs.getInt("age"));
        }

        System.out.println("Data retrieved successfully!");

        rs.close();
        st1.close();
        st.close();
        conn.close();

    }
}