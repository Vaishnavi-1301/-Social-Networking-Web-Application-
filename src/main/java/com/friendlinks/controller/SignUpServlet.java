package main.java.com.friendlinks.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import main.java.com.friendlinks.businesslogic.BusinessService;
import main.java.com.friendlinks.mapper.ObjectMapper;
import main.java.com.friendlinks.models.User;

import java.io.IOException;

public class SignUpServlet extends HttpServlet
{
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException
    {
        ObjectMapper mapper = new ObjectMapper();
        BusinessService businessService = new BusinessService();

        User user = mapper.mapToUser(request);

        if(businessService.saveUserInfo(user))
        {
            System.out.println("User info saved");
        }
        else
        {
            System.out.println("Failed to save user info");
        }
    }
}

