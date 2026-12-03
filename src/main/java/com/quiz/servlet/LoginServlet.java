
package com.quiz.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
public void init() throws ServletException {
    System.out.println("1. Servlet initialized");
}

@Override
protected void service(
        HttpServletRequest request,
        HttpServletResponse response
) throws ServletException, IOException {

    System.out.println("2. Request received");
    super.service(request, response);
}

@Override
public void destroy() {
    System.out.println("3. Servlet destroyed");
}

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("student".equals(username) && "quiz123".equals(password)) {

            // Create student session
            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            // Create cookie
            Cookie cookie = new Cookie("studentName", username);
            cookie.setMaxAge(60 * 60);
            cookie.setHttpOnly(true);
            cookie.setPath(request.getContextPath());

            response.addCookie(cookie);

            // Redirect to quiz
            response.sendRedirect(
                    request.getContextPath() + "/quiz"
            );

        } else {

            response.setContentType("text/html;charset=UTF-8");

            response.getWriter().println(
                    "<html><head><link rel='stylesheet' href='"
                            + request.getContextPath()
                            + "/style.css'></head><body>"
                            + "<div class='container'><div class='card'>"
                            + "<h1>Login Failed</h1>"
                            + "<p class='error-message'>Invalid username or password.</p>"
                            + "<a class='button-link' href='"
                            + request.getContextPath()
                            + "/index.html'>Try Again</a>"
                            + "</div></div></body></html>"
            );
        }
    }
}
