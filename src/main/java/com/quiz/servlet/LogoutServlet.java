
package com.quiz.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Destroy session
        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        // Delete cookie
        Cookie cookie = new Cookie("studentName", "");
        cookie.setMaxAge(0);
        cookie.setPath(request.getContextPath());

        response.addCookie(cookie);

        // Redirect to login page
        response.sendRedirect(
                request.getContextPath() + "/index.html"
        );
    }
}
