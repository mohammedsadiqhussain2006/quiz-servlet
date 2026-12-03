
package com.quiz.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Verify session
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/index.html"
            );
            return;
        }

        // Retrieve submitted answers
        String q1 = request.getParameter("q1");
        String q2 = request.getParameter("q2");
        String q3 = request.getParameter("q3");

        // Calculate marks
        int score = 0;

        if ("Java".equals(q1)) {
            score++;
        }

        if ("Queue".equals(q2)) {
            score++;
        }

        if ("extends".equals(q3)) {
            score++;
        }

        // Store score in session
        session.setAttribute("score", score);

        String username = (String) session.getAttribute("username");

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String context = request.getContextPath();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Quiz Result</title>");
        out.println("<link rel='stylesheet' href='" + context + "/style.css'>");
        out.println("</head>");

        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<div class='card'>");

        out.println("<span class='tag'>EXAMINATION RESULT</span>");

        out.println("<h1>Quiz Completed!</h1>");
        out.println("<p>Student: " + username + "</p>");

        out.println("<div class='score'>" + score + " / 3</div>");

        out.println("<h2>Your Score</h2>");

        if (score == 3) {
            out.println("<div class='result-message'>");
            out.println("<h3>Excellent!</h3>");
            out.println("<p>You answered every question correctly.</p>");
            out.println("</div>");
        } else if (score >= 1) {
            out.println("<div class='result-message'>");
            out.println("<h3>Good Attempt!</h3>");
            out.println("<p>Keep practising to improve your score.</p>");
            out.println("</div>");
        } else {
            out.println("<div class='result-message'>");
            out.println("<h3>Keep Learning!</h3>");
            out.println("<p>Review the concepts and try again.</p>");
            out.println("</div>");
        }

        out.println("<a class='button-link' href='" + context + "/quiz'>Try Again</a>");

        out.println("<a class='button-link' href='" + context + "/logout'>Logout</a>");

        out.println("</div></div>");
        out.println("</body></html>");
    }
}
