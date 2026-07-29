package testdata;

import org.testng.annotations.Test;

import java.sql.*;

public class ReadFromDataBase {

    public static String getUsername;

    public static String getPassword;


    @Test
    public static void dbConnection(){

        String dbUrl = "jdbc:mysql://102.222.124.22:3306/ndosian6b8b7_teaching";
        String dbUsername = "ndosian6b8b7_teaching";
        String dbPassword = "^{SF0a=#~[~p)@l1";


        try (Connection connection = DriverManager.getConnection(dbUrl,dbUsername,dbPassword)) {
            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery("SELECT * FROM UsersLydia WHERE ID = 1")) {

                while (resultSet.next()) {
                    getUsername = resultSet.getString("email");
                    getPassword = resultSet.getString("password");
                    System.out.println("Email" + getUsername + "password" + getPassword);
                }
            }


        } catch (SQLException e) {
            System.out.println("Error execution query"  +e.getMessage() );
        }
        }

    }

