import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
// Deletion operation in sql using java.
public class DelusingExecuteUpdate {
    public static void main(String[] args)throws SQLException,ClassNotFoundException{
        Connection connection=null;
        Statement statement=null;
        String url="jdbc:mysql://localhost:3306/hema";
        String username="root";
        String password="Vardhan@113";
        connection=DriverManager.getConnection(url, username, password);
        System.out.println("The connection got established the implemented class name is "+connection.getClass().getName());
        statement=connection.createStatement();
        System.out.println("THe statement got executed the implemented class name is "+statement.getClass().getName());
        String myquery="DELETE FROM STUDENTSINFO WHERE ID=6;";
        int rowsAffected=statement.executeUpdate(myquery);
        System.out.println("The rows get effected  in number are "+rowsAffected);

        statement.close();
        connection.close();
        System.out.println("The connection got closed.....");

    }
}
