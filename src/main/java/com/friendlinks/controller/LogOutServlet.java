package main.java.com.friendlinks.controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class LogOutServlet extends HttpServlet {

       @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        response.setContentType("text/html");

        String directedPage = "index.jsp";

        HttpSession session = request.getSession(false);

        if (session != null)
        {
            session.invalidate();
        }

        response.sendRedirect(directedPage);

    }


}
