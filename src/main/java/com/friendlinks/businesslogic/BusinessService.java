package main.java.com.friendlinks.businesslogic;

import main.java.com.friendlinks.datalayer.DatabaseConnection;
import main.java.com.friendlinks.mapper.ObjectMapper;
import main.java.com.friendlinks.models.User;

import java.sql.ResultSet;
import java.sql.Statement;

public class BusinessService
{
    public Boolean saveUserInfo(User user)
    {
        Statement statement = DatabaseConnection.getStatement();
        String query = "insert into user(first_name, last_name, email, dob, gender, password,created_date, updated_date) values('"+user.getFirstName()+"','"+user.getLastName()+"','"+user.getEmail()+"','"+user.getDob()+"','"+user.getGender()+"','"+user.getPassword()+"',current_timestamp, current_timestamp);";
        try
        {
            int isSaved = statement.executeUpdate(query);
            if(isSaved == 1)
                return true;
        }
        catch (Exception exception)
        {
            exception.printStackTrace();
        }
        return false;
    }

    public User authenticateUser(String username, String password)
    {
        User user = null;
        ObjectMapper mapper = new ObjectMapper();
        Statement statement = DatabaseConnection.getStatement();
        String query = "select * from user where email='"+username+"' and password='"+password+"';";

        try
        {
            ResultSet resultSet = statement.executeQuery(query);

            if(resultSet.first())
            {
                user = mapper.mapToUser(resultSet);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        return user;
    }
}
