package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                String url = "jdbc:mysql://localhost:3306/maxit221"; 
                String user = "root";
                String password = "";

                connection = DriverManager.getConnection(url, user, password);
                System.out.println("Connexion réussie à MySQL !");
            } catch (SQLException e) {
                System.out.println("Erreur de connexion : " + e.getMessage());
            } catch (ClassNotFoundException e) {
                System.out.println("Driver JDBC non trouvé : " + e.getMessage());
            }
        }
        return connection;
    }
}
