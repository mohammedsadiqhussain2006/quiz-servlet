
package com.quiz.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Check existing session
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/index.html"
            );
            return;
        }

        String username = (String) session.getAttribute("username");

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String context = request.getContextPath();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Online Quiz</title>");
        out.println("<link rel='stylesheet' href='" + context + "/style.css'>");
        out.println("</head>");

        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<div class='card'>");

        out.println("<span class='tag'>EXAMINATION</span>");

        out.println("<h1>Java Knowledge Quiz</h1>");
        out.println("<p>Welcome, " + username + "!</p>");
        out.println("<p>Answer all three questions. Each question carries one mark.</p>");

        out.println("<form action='" + context + "/result' method='post'>");

        // Question 1
        out.println("<div class='question'>");
        out.println("<h3>1. Which language runs on the JVM?</h3>");

        out.println("<label class='option'><input type='radio' name='q1' value='Java' required> Java</label>");
        out.println("<label class='option'><input type='radio' name='q1' value='Python'> Python</label>");
        out.println("<label class='option'><input type='radio' name='q1' value='C'> C</label>");
        out.println("</div>");

        // Question 2
        out.println("<div class='question'>");
        out.println("<h3>2. Which data structure follows FIFO?</h3>");

        out.println("<label class='option'><input type='radio' name='q2' value='Stack' required> Stack</label>");
        out.println("<label class='option'><input type='radio' name='q2' value='Queue'> Queue</label>");
        out.println("<label class='option'><input type='radio' name='q2' value='Tree'> Tree</label>");
        out.println("</div>");

        // Question 3
        out.println("<div class='question'>");
        out.println("<h3>3. Which keyword is used to inherit a Java class?</h3>");

        out.println("<label class='option'><input type='radio' name='q3' value='implements' required> implements</label>");
        out.println("<label class='option'><input type='radio' name='q3' value='extends'> extends</label>");
        out.println("<label class='option'><input type='radio' name='q3' value='import'> import</label>");
        out.println("</div>");

        out.println("<button type='submit' class='primary-button'>Submit Examination →</button>");

        out.println("</form>");

        out.println("<p><a href='" + context + "/logout'>Logout</a></p>");

        out.println("</div></div>");
        out.println("</body></html>");
    }
}
