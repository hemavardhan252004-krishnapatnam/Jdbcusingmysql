import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insertioninjdbc {
    public static void main(String[] args)throws SQLException{
        Connection connection=null;
        Statement statement=null;
        String url="jdbc:mysql://localhost:3306/hema";
        String username="root";
        String password="Vardhan@113";
        connection=DriverManager.getConnection(url,username,password);
        System.out.println("THe connection got Established  the Implementation class is "+connection.getClass().getName());
        statement=connection.createStatement();
        System.out.println("The Statement got created the implementation class for the statement is "+statement.getClass().getName());
        String Query="insert into studentsinfo (id,name,age,course) values(4,`Vardhan`,21,2);";
        int rowsAffected=statement.executeUpdate(Query);
        System.out.println("The no.of rows get effected are "+rowsAffected);

        statement.close();
        connection.close();

    }
}
