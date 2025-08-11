import java.sql.*;

class ScrollResultSet {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/user", "root", "");
            Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet rs = st.executeQuery("select * from Movies");
            System.out.println("RECORDS IN THE TABLE...");
            while (rs.next()) {
                System.out.println(rs.getString(1) + " " + rs.getString(2));
            }
            rs.first();
            System.out.println("FIRST RECORD...");
            System.out.println(rs.getString(1) + " " + rs.getString(2));
            rs.absolute(3);
            System.out.println("THIRD RECORD...");
            System.out.println(rs.getString(1) + " " + rs.getString(2));
            rs.last();
            System.out.println("LAST RECORD...");
            System.out.println(rs.getString(1) + " " + rs.getString(2));
            rs.previous();
            rs.relative(-1);
            System.out.println("FIRST RECORD...");
            System.out.println(rs.getString(1) + " " + rs.getString(2));
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}