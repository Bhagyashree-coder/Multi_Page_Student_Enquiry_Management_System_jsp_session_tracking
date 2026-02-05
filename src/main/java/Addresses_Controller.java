import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Addresses;

import java.io.IOException;

@WebServlet("/addresses_controller")
public class Addresses_Controller extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Addresses address = new Addresses();


        address.address_line = Integer.parseInt(req.getParameter("address_line"));
        address.city = req.getParameter("city");
        address.pincode = Integer.parseInt(req.getParameter("pincode"));
        address.state = req.getParameter("state");
        address.country = req.getParameter("country");

        HttpSession session = req.getSession();
        session.setAttribute("Address",address);

        resp.sendRedirect("education_details.jsp");

    }
}


