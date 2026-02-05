<%@ page import= " model.Users" %>
<%@ page import = "model.Addresses" %>
 <%@ page import = "model.Courses" %>
 <%@ page import = "model.Education" %>

<%
 Users user = (Users) session.getAttribute("User");
  Addresses address =  (Addresses)    session.getAttribute("Address");
    Education edu =  (Education)    session.getAttribute("Education");
       Courses course = (Courses)   session.getAttribute("Course");


%>

<html>
<body>



<h1 align='center'>Preview Page </h1>
<br><hr><br>



<h3>User Details : </h3>

First Name : <%= user.first_name   %> <br>
Last Name :  <%= user.last_name %><br>
Mobile Number : <%= user.mobile_no %><br>
Email :  <%=user.email %><br>
Gender : <%= user.gender %><br>
Date of Birth : <%=  user.dob %>

<br><hr><br>



<h3>Address Details : </h3>

Address Line : <%=  address.address_line %><br>
City :  <%=  address.city  %><br>
Pincode :  <%=   address.pincode %><br>
State :  <%= address.state  %><br>
Country :  <%= address.country %>

<br><hr><br>



  <h3>Education Details : </h3>

College Name : <%=  edu.college_name  %><br>
University : <%=  edu.university %><br>
Percentage : <%=     edu.percentage   %><br>
Year of Passing : <%=   edu.year_of_passing %><br>
Specialization : <%=    edu.specialization  %><br>

<br><hr><br>




<h3>Course Details : </h3>


Course Name : <%= course.course_name %><br>
Duration : <%=   course.duration %><br>
Instructor : <%=  course.instructor  %>

<br><hr><br>



<a href="database"> Save Details </a>



</body>
</html>

