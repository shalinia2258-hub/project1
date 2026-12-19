

package in.kce.wad.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        String username =
            (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();

        List<User> users = dao.getAllUsers();

        response.getWriter().println(
            "<html><head><title>Hospital Welcome</title>"
            + "<style>"
            + "body{font-family:Arial;background:#eef2f7;}"
            + ".box{width:650px;margin:50px auto;"
            + "background:white;padding:25px;}"
            + "table{width:100%;border-collapse:collapse;}"
            + "th,td{border:1px solid #aaa;padding:10px;}"
            + "th{background:#dce8f1;}"
            + "</style></head><body>"
            + "<div class='box'>"
            + "<h2>Welcome, " + username + "!</h2>"
            + "<h3>Login Successful</h3>"
            + "<h3>Registered Patients</h3>"
            + "<table><tr><th>ID</th>"
            + "<th>Username</th><th>Email</th></tr>"
        );

        for (User u : users) {

            response.getWriter().println(
                "<tr><td>" + u.getId() + "</td>"
                + "<td>" + u.getUsername() + "</td>"
                + "<td>" + u.getEmail() + "</td></tr>"
            );
        }

        response.getWriter().println(
            "</table><br>"
            + "<a href='LogoutServlet'>Logout</a>"
            + "<hr>Register Number: 50"
            + "</div></body></html>"
        );
    }
}
