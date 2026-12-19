


package in.kce.wad.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import in.kce.wad.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("login.html");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        boolean result = dao.login(username, password);

        if (result) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            response.getWriter().println(
                "<html><body style='text-align:center;"
                + "font-family:Arial;padding:80px;'>"
                + "<h2 style='color:red;'>"
                + "Invalid username or password!</h2>"
                + "<a href='login.html'>Try Again</a>"
                + "</body></html>"
            );
        }
    }
}
