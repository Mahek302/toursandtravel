//STEP 1. Import required packages
import java.sql.*;

public class JDBCSelect {
   // JDBC driver name and database URL
   static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";  
   static final String DB_URL = "jdbc:mysql://localhost/tours_and_travel";

   //  Database credentials
   static final String USER = "root";
   static final String PASS = "";
   
   public static void main(String[] args) {
   Connection conn = null;
   Statement stmt = null;
   try{
      //STEP 2: Register JDBC driver
      Class.forName("com.mysql.jdbc.Driver");
      System.out.println("Driver Loaded Successfully...");
      //STEP 3: Open a connection
      System.out.println("Connecting to a selected database...");
      conn = DriverManager.getConnection(DB_URL, USER, PASS);
      System.out.println("Connected database successfully...");
      
      //STEP 4: Execute a query
      System.out.println("Creating statement...");
      stmt = conn.createStatement();
      String sql = "Select * from admins";
      ResultSet rs = stmt.executeQuery(sql);
      
      System.out.println("Admin id\t "  + "Username\t"+ "Password\t ");
      while(rs.next()){
         //Retrieve by column name
         int admin_id  = rs.getInt("admin_id");
         String username = rs.getString("username");
         float password = rs.getFloat("password");

         System.out.println(admin_id+"\t"+username+"\t"+password+"\t\t");
      }
      rs.close();
   }catch(SQLException se){
      //Handle errors for JDBC
      se.printStackTrace();
   }catch(Exception e){
      //Handle errors for Class.forName
      e.printStackTrace();
   }
   System.out.println("End of Program!");
}//end main
}//end JDBCExample