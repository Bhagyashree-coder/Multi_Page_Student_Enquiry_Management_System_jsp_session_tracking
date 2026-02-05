<%

HttpSession session = req.getSession();
 User user = session.getAttribute("User");
  Addresses address =      session.getAttribute("Address");
    Education edu =      session.getAttribute("Education");
       Courses course =    session.getAttribute("Course");


%>

<html>
<body>



<h1 align='center'>Preview Page </h1>
<br><hr><br>



<h3>User Details : </h3>

First Name : <%= user.first_name   %>
Last Name :  <%= user.last_name %>
Mobile Number : <%= user.mobile_no %>
Email :  <%=user.email %>
Gender : <%= user.gender %>
Date of Birth : <%=  user.dob %>

<br><hr><br>



<h3>Address Details : </h3>

Address Line : <%=  address.address_line %>
City :  <%=  address.city  %>
Pincode :  <%=   address.pincode %>
State :  <%= address.state  %>
Country :  <%= address.country %>

<br><hr><br>



  <h3>Education Details : </h3>

College Name : <%=  edu.college_name  %>
University : <%=  edu.university %>
Percentage : <%=     edu.percentage   %>
Year of Passing : <%=   edu.year_of_passing %>
Specialization : <%=    edu.specialization  %>

<br><hr><br>




<h3>Course Details : </h3>

course Name : <%= course.course_name %>
Duration : <%=   course.duration %>
Instructor : <%=  course.instructor  %>

<br><hr><br>



<a href="database"> Save Details </a>

</body>
</html>












