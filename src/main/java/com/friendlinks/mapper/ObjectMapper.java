package main.java.com.friendlinks.mapper;

import jakarta.servlet.http.HttpServletRequest;
import main.java.com.friendlinks.models.User;

import java.sql.ResultSet;

public class ObjectMapper
{
    public User mapToUser(HttpServletRequest request)
    {
        User user = new User();

        user.setFirstName(request.getParameter("firstName"));
        user.setLastName(request.getParameter("lastName"));
        user.setEmail(request.getParameter("email"));
        user.setDob (request.getParameter("dob"));
        user.setGender(request.getParameter("gender"));
        user.setPassword(request.getParameter("password"));

        return user;
    }

    public User mapToUser(ResultSet resultSet) throws Exception
    {
        return new User(resultSet.getInt("id"),
                                resultSet.getString("first_name"),
                                resultSet.getString("last_name"),
                                resultSet.getString("email"),
                                resultSet.getString("dob"),
                                resultSet.getString("gender")
                                );
    }
}
