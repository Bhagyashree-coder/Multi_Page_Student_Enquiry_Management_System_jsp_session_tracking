import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/database")
public class DBStore extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        HttpSession session = req.getSession();

        model.Users user = (model.Users) session.getAttribute("User");
        model.Addresses address = (model.Addresses) session.getAttribute("Address");
       model.Education edu = (model.Education) session.getAttribute("Education");
        model.Courses course =(model.Courses) session.getAttribute("Course");

        Insert_into_Database.user_insert(user.first_name,user.last_name,user.mobile_no,user.email,user.gender,user.dob);

        Insert_into_Database.address_insert(address.address_line,address.city,address.pincode,address.state,address.country);


        Insert_into_Database  .education_insert(edu.college_name,edu.university,edu.percentage,edu.year_of_passing,edu.specialization );

        Insert_into_Database.course_insert( course.course_name,course.duration, course.instructor);

        resp.sendRedirect("Database_Insertion_Confirmation.jsp");


    }
}
