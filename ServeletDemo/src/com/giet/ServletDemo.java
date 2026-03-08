package com.giet;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ServletDemo extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)
        {
            try {
            String name = request.getParameter("username");
            String email = request.getParameter("email");
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<h2>Welcome " + name + "</h2>");
            out.println("<p> Your Email :" + email + "</p>");
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
