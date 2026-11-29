package ac.rca.oop;
import java.sql.*;

public class jdbc {

    public static void main(String[] args){

        String url = "jdbc:postgresql://localhost:5432/attendance_db";
        String name = "postgres";
        String password = "00000000";

        try(
                Connection conn = DriverManager.getConnection(url,name,password);
                Statement stmt = conn.createStatement();
                ){


                System.out.println("database connected successfully");
        }
        catch(SQLException e){

            System.out.println("connection interrupted");

            e.printStackTrace();

        }

    }
}
