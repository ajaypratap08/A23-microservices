import java.sql.*;

public class DemoJdbc {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/demo";
        String uname = "postgres";
        String pass = "9999";

        Connection con = DriverManager.getConnection(url, uname, pass);
//        Statement st = con.createStatement();

        // Show existing data
        String sql = "Insert into Student values(?, ?, ?)";
        int sid = 8;
        String sname = "Ayush";
        int marks = 48;
        PreparedStatement ps  = con.prepareStatement(sql);// IT I LIKE A MESSANGER SQL<-JDBC
        ps.setInt(1,sid);
        ps.setString(2,sname);
        ps.setInt(3,marks);
        ps.executeUpdate();//EXECUTEING QUERY
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT sid, sname, marks FROM student");
        show(rs);
        System.out.println("Connected to database successfully");
        show(rs);

//        // Insert new data
//        System.out.println("Inserting the data");
//        sql = "INSERT INTO student (sid, sname, marks) VALUES (7,'Ramesh',44)";
//        // Use executeUpdate instead of execute for INSERT/DELETE for better clarity
//        int rowsInserted = st.executeUpdate(sql);
//        System.out.println("Rows inserted: " + rowsInserted);
//
//        // Show updated data
//        rs = st.executeQuery("SELECT sid, sname, marks FROM student"); // ❌ New ResultSet needed
//        show(rs);
//
//        // Delete data
//        System.out.println("Deleting the data");
//        sql = "DELETE FROM student WHERE sid = 6";
//        int rowsDeleted = st.executeUpdate(sql);
//        System.out.println("Rows deleted: " + rowsDeleted);
//
//        rs = st.executeQuery("SELECT sid, sname, marks FROM student"); // ❌ New ResultSet needed
//        show(rs);

        // Close resources
        rs.close();
        ps.close();
        con.close();
        System.out.println("Disconnected Successfully");
    }

    public static void show(ResultSet rs) throws SQLException {
        System.out.println("Sid   SName   Marks");
        while(rs.next()){
            int sid = rs.getInt("sid");
            String sname = rs.getString("sname");
            int mark = rs.getInt("marks");
            System.out.println(sid + "     " + sname + "     " + mark);
        }
    }
}
