import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MyConnection {
    public static void main(String[] args) {
        Connection connection=null;
        Statement statement=null;
        ResultSet resultset=null;
        try{
            
            //step1: Load the registers
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully...");
            //step2: Establish the Connection with Database
            String url="jdbc:mysql://localhost:3306/hema";
            String username="root";
            String password="Vardhan@113";
            connection=DriverManager.getConnection(url, username, password);
            System.out.println("connection established Successfully...");
            System.out.println("The implementation class is "+connection.getClass().getName());
            //step 3: create statement object and send the Query
            String sqlQuery="select * from studentsinfo;";
            statement=connection.createStatement();
            System.out.println("The implementation class name is: "+statement.getClass().getName());
            resultset=statement.executeQuery(sqlQuery);
            System.out.println("The implementation class name is: "+resultset.getClass().getName());

            System.out.println();
            System.out.println("id\\name\\Age\\course ");
            //step 4: process the result set
            while (resultset.next()) {
                Integer id=resultset.getInt(1);
                String name=resultset.getString(2);
                Integer age=resultset.getInt(3);
                Integer course=resultset.getInt(4);

                System.out.println(id+"\t"+name+"\t"+age+"\t"+course+"\t");

            }

        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }catch(SQLException se){
            se.printStackTrace();
        }finally{
            if(connection!=null){
                try{
                    connection.close();
                    System.out.println("Connection closed.....");
                }catch(SQLException se){
                    se.printStackTrace();

                }
            }
        }
        
    }
}
