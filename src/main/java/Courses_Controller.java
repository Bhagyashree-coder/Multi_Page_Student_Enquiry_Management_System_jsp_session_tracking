import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Courses;

import java.io.IOException;

@WebServlet("/courses_controller")
public class Courses_Controller extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Courses course = new Courses();

      course.course_name = req.getParameter("course");
       course.duration = Integer.parseInt(req.getParameter("duration"));
     course.instructor = req.getParameter("instructor_name");


        HttpSession session = req.getSession();
        session.setAttribute("Course",course);

        resp.sendRedirect("preview_page.jsp");

    }
}
