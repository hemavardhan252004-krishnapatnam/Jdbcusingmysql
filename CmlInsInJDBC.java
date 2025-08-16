import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
public class CmlInsInJDBC {
    public static void main(String[] args)throws SQLException{
        Connection connection=null;
        Statement statement=null;
        String url="jdbc:mysql://localhost:3306/hema";
        String username="root";
        String password="Vardhan@113";
        connection=DriverManager.getConnection(url,username,password);
        System.out.println("The connection got Established the implementation class for connection is "+connection.getClass().getName());
        statement=connection.createStatement();
        System.out.println("The statement got created the implementation class for the Statement is "+statement.getClass().getName());
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the id of the person: ");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the name of the person: ");
        String name=sc.next();
        System.out.println("Enter the Age of the Person: ");
        int age=sc.nextInt();
        System.out.println("Enter the Course of the Person: ");
        int course=sc.nextInt();
        System.out.println("Enter the Gender here like 'M' or 'F' or 'O' ");
        String Gender=sc.next();
        String SQLStatemt=String.format("insert into Studentsinfo(`id`,`name`,`age`,`course`,`gender`) values(%d,'%s',%d,%d,'%\s')" ,id,name,age,course,Gender);
        System.out.println(SQLStatemt);
        int rowsAffected=statement.executeUpdate(SQLStatemt);
        System.out.println("The no.of rows affected after insertion is "+rowsAffected);
        statement.close();
        connection.close();
        sc.close();
    }
}
