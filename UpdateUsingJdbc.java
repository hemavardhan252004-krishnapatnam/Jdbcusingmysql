import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateUsingJdbc {
    public static void main(String[] args)throws SQLException{
        Connection connection=null;
        Statement statement=null;
        String url="jdbc:mysql://localhost:3306/hema";
        String username="root";
        String password="Vardhan@113";
        connection=DriverManager.getConnection(url,username,password);
        System.out.println("The connection got Established "+connection.getClass().getName());
        statement=connection.createStatement();
        System.out.println("The statement got created the statement implementation class is "+statement.getClass().getName());
        String Myquery="Update studentsinfo set course=5 where id=3;";
        int rowsAffected=statement.executeUpdate(Myquery);
        System.out.println("The no.of rows get effected by udating this statement are "+rowsAffected);

        statement.close();
        System.out.println("The Statement is closed");
        connection.close();

        System.out.println("The connection is closed");
    }
}
