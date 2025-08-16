import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class NewSqlSetup {
    public static void main(String[] args) throws SQLException{
        Connection connection=null;
        Statement statement=null;
        ResultSet resultset=null;
        String url="jdbc:mysql://localhost:3306/hema";
        String username="root";
        String password="Vardhan@113";
        connection=DriverManager.getConnection(url, username, password);
        System.out.println("The implementation class for the connection is"+connection.getClass().getName());
        String MyQuery="Select* From studentsinfo";
        statement=connection.createStatement();
        System.out.println("The Implementation class for the statement class is"+statement.getClass().getName());
        resultset=statement.executeQuery(MyQuery);
        System.out.println("The Implementation class for the result set is "+resultset.getClass().getName());

        System.out.println();

        System.out.println("id  \t name\t  age  \t course  \t");

        while (resultset.next()) {
            Integer id= resultset.getInt(1);
            String name=resultset.getString(2);
            Integer age=resultset.getInt(3);
            Integer course=resultset.getInt(4);

            System.out.println(id+"\t"+name+"\t"+age+"\t"+course+"\t");
        }
        resultset.close();
        statement.close();
        connection.close();
        System.out.println("The connection is closed......");
    }
}
