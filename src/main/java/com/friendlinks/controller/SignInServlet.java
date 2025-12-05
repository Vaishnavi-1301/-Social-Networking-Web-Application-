package main.java.com.friendlinks.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import main.java.com.friendlinks.businesslogic.BusinessService;
import main.java.com.friendlinks.models.User;

import java.io.IOException;
import java.io.PrintWriter;

import static java.nio.file.Files.setAttribute;

public class SignInServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String nextPage = "index.jsp";
        PrintWriter out = response.getWriter();
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        BusinessService businessService = new BusinessService();

        User user = businessService.authenticateUser(username, password);

        if(user != null)
        {
            nextPage = "home.jsp";

            HttpSession session = request.getSession();
            session.setAttribute("user",user);


            //request.setAttribute("userKey", username);
        }
        else
        {
            request.setAttribute("errorMsg", "User could not be found, please enter correct username and password");
        }

        response.sendRedirect(nextPage);
        /*RequestDispatcher requestDispatcher = request.getRequestDispatcher(nextPage);
        requestDispatcher.forward(request,response);
*/
        
    }



}
