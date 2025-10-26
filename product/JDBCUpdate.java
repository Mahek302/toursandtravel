//STEP 1. Import required packages
import java.sql.*;

public class JDBCUpdate {
   // JDBC driver name and database URL
   static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";  
   static final String DB_URL = "jdbc:mysql://localhost/test";

   //  Database credentials
   static final String USER = "root";
   static final String PASS = "";
   
   public static void main(String[] args) {
   Connection conn = null;
   Statement stmt = null;
   try{
      //STEP 2: Register JDBC driver
      Class.forName("com.mysql.jdbc.Driver");

      //STEP 3: Open a connection
      System.out.println("Connecting to a selected database...");
      conn = DriverManager.getConnection(DB_URL, USER, PASS);
      System.out.println("Connected database successfully...");
      
      //STEP 4: Execute a query
      System.out.println("Creating statement...");
      stmt = conn.createStatement();
      String sql = "UPDATE product " +
                   "SET price = 8 WHERE code=1";
      int rows_updated=stmt.executeUpdate(sql);
      System.out.println("No. of Rows Updated="+rows_updated);

      // Now you can extract all the records
      // to see the updated records
      sql = "SELECT * FROM product";
      ResultSet rs = stmt.executeQuery(sql);

      while(rs.next()){
         //Retrieve by column name
         int code  = rs.getInt("code");
         String name = rs.getString("name");
         int qty  = rs.getInt("qty");
         float price  = rs.getFloat("price");

         //Display values
         System.out.print("Code: " + code);
         System.out.print(", Name: " + name);
         System.out.print(", Quantity: " + qty);
         System.out.println(",Price: " + price);
      }
      rs.close();
   }catch(SQLException se){
      //Handle errors for JDBC
      se.printStackTrace();
   }catch(Exception e){
      //Handle errors for Class.forName
      e.printStackTrace();
   }finally{
      //finally block used to close resources
     
      try{
         if(conn!=null)
            conn.close();
      }catch(SQLException se){
         se.printStackTrace();
      }//end finally try
   }//end try
   System.out.println("End of Program");
}//end main
}//end JDBCExample