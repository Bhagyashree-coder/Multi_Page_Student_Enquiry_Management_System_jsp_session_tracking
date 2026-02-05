import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Education;

import java.io.IOException;

public
@WebServlet("/education_controller")class Education_Controller extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Education edu = new Education();

        edu.college_name = req.getParameter("college_name");
    edu.university = req.getParameter("university");
        edu.percentage = Double.parseDouble(req.getParameter("percentage"));
       edu.year_of_passing = Integer.parseInt(req.getParameter("year"));
      edu.specialization = req.getParameter("specialization");


        HttpSession session = req.getSession();
        session.setAttribute("Education",edu);

      resp.sendRedirect("course_details.jsp");

    }
}
