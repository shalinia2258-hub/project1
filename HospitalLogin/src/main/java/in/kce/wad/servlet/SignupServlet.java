



package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("signup.html");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User u = new User();

        u.setUsername(username);
        u.setPassword(password);
        u.setEmail(email);

        UserDAO dao = new UserDAO();

        boolean result = dao.register(u);

        PrintWriter out = response.getWriter();

        out.println("<html><body style='text-align:center;"
                + "font-family:Arial;padding:80px;'>");

        if (result) {

            out.println("<h2 style='color:green;'>"
                    + "Registration Successful!</h2>");

            out.println("<a href='login.html'>Login Now</a>");

        } else {

            out.println("<h2 style='color:red;'>"
                    + "Registration Failed!</h2>");

            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("</body></html>");
    }
}
