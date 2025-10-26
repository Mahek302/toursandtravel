//STEP 1. Import required packages
import java.sql.*;
import java.util.*;
class ProductDBDemo {

public static void main(String[] args) 
{
   
  // Database Connection
  String db="tours_and_travel"; // Specify database name to connect with
  Connection conn=DBConnect.dbConnect(db);
  //System.out.println(conn);
  System.out.println("Enter 1 to view, 2 to insert the product details:");
  Scanner sc=new Scanner(System.in);
  int choice=sc.nextInt();
  Statement stmt=null; 

  try
  {
        switch(choice)
        {
            case 1:
                  
                  stmt = conn.createStatement();
                  String sql = "Select * from admins";
                  ResultSet rs = stmt.executeQuery(sql);
                  
                  System.out.println("Name\t"+ "Password");
                  while(rs.next()){
                     //Retrieve by column name
                     String name  = rs.getString("username");
                     String pass = rs.getString("password");
                    

                     System.out.println(name+"\t"+pass);
                  }
                  rs.close();
               

                  break;
            case 2: 

                     int id=3;
                     String un="abc",pass="def";

                     String sql1="insert into admins(admin_id,username,password) values("+id+",'"+un+"','"+pass+"')";
                     System.out.println(sql1);
                     stmt = conn.createStatement();
                     
                     int status = stmt.executeUpdate(sql1);

                      System.out.println(status);
                  System.out.println("Not yet Implemented");
                  break;
            default:
                     System.out.println("Invalid Choice");
                     System.exit(0);
        } // end of switch 
   }//End of try
   catch(SQLException se)
   {
       //Handle errors for JDBC
       se.printStackTrace();

    }
    catch(Exception e)
    {
       //Handle errors for Class.forName
       e.printStackTrace();
    }
   finally
   {
      //finally block used to close resources
         try {
         if(conn!=null)
         {
            conn.close(); 
         }
         } // try ends
         catch(SQLException se){
         se.printStackTrace();
         }
   }//end finally

} // end of main()


   
}//end ProductDBDemo class