import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestApp{
    public static void main(String[] args) {
        Connection connection=null;
        try{
            //Step 1: Load and Register the Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("The class Loaded successfully");
            //Step 2: Establish the Connection
            String url="jdbc:mysql://localhost:3306/hema";
            String username="root";
            String password="Vardhan@113";
            connection=DriverManager.getConnection(url, username, password);
            System.out.println("Connection establishedd successfully.....");
            System.out.println("The implementation class name is"+connection.getClass().getName());
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        catch(SQLException e){
            e.printStackTrace();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}