import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbc {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/jfsjd00002";
        String username = "root";
        String password = "Ramesh@7019";
        
        Connection conn = DriverManager.getConnection(url, username, password);
        PreparedStatement st = conn.prepareStatement("insert into learner(name,age) values(?,?)");

        st.setString(1, "Ramesh");
        st.setInt(2, 24);
        st.executeUpdate();
        st.setString(1, "Suresh");
        st.setInt(2, 25);
        st.executeUpdate();
        st.setString(1, "Mahesh");
        st.setInt(2, 26);
        st.executeUpdate();

        System.out.println("Data inserted successfully!");
        st.close();
        conn.close();

    }
}