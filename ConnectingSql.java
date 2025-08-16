import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectingSql {
    public static void main(String[] args)throws SQLException,Exception{
        Connection connection=null;
        Statement statement=null;
        ResultSet resultset=null;

        // //Step1: loading the mysql Drivers
        // Class.forName("com.mysql.cj.jdbc.Driver");
        // System.out.println("Driver loaded Successfully");

        //step2: connecting to Sql
        String url="jdbc:mysql://localhost:3306/hema";
        String username="root";
        String password="Vardhan@113";
        connection=DriverManager.getConnection(url,username,password);
        System.out.println("The connection established successfully");
        System.out.println("The Implementation class is "+connection.getClass().getName());

        //create statement object and send the query:
        String mysqlQuery="SELECT id,name,age,course From Studentsinfo;";
        statement=connection.createStatement();
        System.out.println("The statement got created ");
        System.out.println("The implementation class for the statement is "+statement.getClass().getName());
        resultset=statement.executeQuery(mysqlQuery);
        System.out.println("The implementation class for the ResultSet is "+resultset.getClass().getName());
        System.out.println();
        System.out.println("id\t name\t age\t course\t");
        System.out.println("==================================================");
        //step 4: print the data
        while (resultset.next()) {
            Integer id=resultset.getInt(1);
            String name=resultset.getString(2);
            Integer age=resultset.getInt(3);
            Integer Course=resultset.getInt(4);

            System.out.println(id+"\t"+name+"\t"+age+"\t"+Course);
        }
        resultset.close();
        statement.close();
        connection.close();
        System.out.println("The connection is closed..........");
    // }catch(ClassNotFoundException e){
    //     e.printStackTrace();
        // if(connection!=null){
        //     try{
        //         connection.close();
        //         System.out.println();
        //         System.out.println();
        //         System.out.println("THe connection is closed.........");
        //     }catch(SQLException e){
        //         e.printStackTrace();
        //     }
        // }
    }
}
