package main.java.com.friendlinks.datalayer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseConnection
{
    public static Statement getStatement()
    {
        Statement statement = null;
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/social_media?verifyServerCertificate=false&useSSL=false", "root", "root");

            statement = connection.createStatement();

        }
        catch (Exception exception)
        {
            exception.printStackTrace();
        }

        return statement;
    }
}
