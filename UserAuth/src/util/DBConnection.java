package util;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    
    private static final String URL = 
    "jdbc:mysql://localhost:3306/db1?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "Your UserName";
    private static final String PASSWORD= "Your Password";

    public static Connection 
    getConnection() {
        try
         {
            Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    } catch (Exception e){
        e.printStackTrace();
        return null;
    }
    
}

}
    



