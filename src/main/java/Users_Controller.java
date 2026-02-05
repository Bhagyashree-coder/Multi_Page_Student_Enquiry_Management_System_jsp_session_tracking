import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Users;

import java.io.IOException;

@WebServlet("/users_controller")
public class Users_Controller extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        Users user = new Users();

        user.first_name = req.getParameter("first_name");
        user.last_name = req.getParameter("last_name");
        user.mobile_no = Long.parseLong(req.getParameter("mobile_number"));
        user.email = req.getParameter("email");
        user.gender = req.getParameter("gender");
        user.dob = req.getParameter("dob");

        HttpSession session = req.getSession();
        session.setAttribute("User",user);

        resp.sendRedirect("address_details.jsp");

    }
}