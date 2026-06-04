import java.sql.*;

public class employee {
    public static void main(String[] args) throws Exception {

        String url = "jdbc:mysql://localhost:3306/edata";
        String username = "root";
        String password = "Ramesh@7019";

        Connection conn = DriverManager.getConnection(url, username, password);

        String insertSql = "insert into employee(id, name, salary, role) values(?,?,?,?)";
        PreparedStatement st = conn.prepareStatement(insertSql);

        st.setInt(1, 107);
        st.setString(2, "Rameshn");
        st.setInt(3, 50000);
        st.setString(4, "Developer");
        st.executeUpdate();

        st.setInt(1, 108);
        st.setString(2, "Naresha");
        st.setInt(3, 80000);
        st.setString(4, "Analyst");
        st.executeUpdate();

        st.setInt(1, 109);
        st.setString(2, "Vikasha");
        st.setInt(3, 90000);
        st.setString(4, "Architect");
        st.executeUpdate();

        System.out.println("Data inserted successfully\n");

        String selectSql = "select * from employee";
        PreparedStatement st1 = conn.prepareStatement(selectSql);

        ResultSet rs = st1.executeQuery();

        System.out.println("Employee Data:");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " | " +
                            rs.getString("name") + " | " +
                            rs.getInt("salary") + " | " +
                            rs.getString("role"));
        }

        rs.close();
        st1.close();
        st.close();
        conn.close();

        System.out.println("\nConnection closed successfully");
    }
}