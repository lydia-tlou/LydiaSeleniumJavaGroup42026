package testdata;

import org.testng.annotations.Test;

import java.sql.*;

public class ReadFromDataBase {

    public static String getUsername;

    public static String getPassword;



    public static void dbConnection() {

        String dbUrl = "jdbc:mysql://102.222.124.22:3306/ndosian6b8b7_teaching";
        String dbUsername = "ndosian6b8b7_teaching";
        String dbPassword = System.getenv("DB_PASSWORD");

        String sql = "SELECT * FROM UsersLydia WHERE ID = 3";


        try (Connection connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword)) {


            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(sql)) {

                while (resultSet.next()) {
                    getUsername = resultSet.getString("email");
                    getPassword = resultSet.getString("password");

                    System.out.println("Credentials loaded from database.");
                }
            }


        } catch (SQLException e) {
            System.out.println("Database connection failed:" + e.getMessage());

            getUsername = System.getProperty("test.username", System.getenv("TEST_USERNAME"));

            getPassword = System.getProperty("test_password", System.getenv("TEST_PASSWORD"));

            if (getUsername == null || getUsername.trim().isEmpty() || getPassword == null || getPassword.trim().isEmpty()) {

                throw new RuntimeException("Unable to load test credentials from database or CI.", e);

            }

            System.out.println("Using CI test credentials");

        }
    }





    }


