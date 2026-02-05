import model.Users;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Insert_into_Database {
    static int user_id ;

    public static void get_user_id() {
        try {

            Connection conObj = DBConnection.establishConnection();

            PreparedStatement ps = conObj.prepareStatement("SELECT user_id_seq.nextval FROM dual");
            ResultSet rs = ps.executeQuery();
            rs.next();

             user_id = rs.getInt(1);

            conObj.close();

        } catch (Exception e) {
            e.printStackTrace();
        }


    }



            public static void user_insert(String fname, String lname, long mobile, String email, String gender, String dob) {
        try {get_user_id();

            Connection conObj = DBConnection.establishConnection();

            String query = "insert into user_multi_page values (?,?,?,?,?,?,TO_DATE(?, 'YYYY-MM-DD'))";

            PreparedStatement stmt = conObj.prepareStatement(query);
            stmt.setInt(1, user_id);
            stmt.setString(2, fname);
            stmt.setString(3, lname);
            stmt.setLong(4, mobile);
            stmt.setString(5, email);
            stmt.setString(6, gender);
            stmt.setString(7, dob);


            int count = stmt.executeUpdate();

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public static void address_insert(int addline, String city, int pin, String state, String country) {

        try {
            Connection conObj = DBConnection.establishConnection();

            String query = "insert into addresses values (address_id_seq.nextval,?,?,?,?,?,?)";

            PreparedStatement stmt = conObj.prepareStatement(query);
            stmt.setInt(1, user_id);
            stmt.setInt(2, addline);
            stmt.setString(3, city);
            stmt.setInt(4, pin);
            stmt.setString(5, state);
            stmt.setString(6, country);


            int count = stmt.executeUpdate();

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public static void education_insert(String clgname, String university, double percentage, int year, String
            specialization) {


        try {
            Connection conObj = DBConnection.establishConnection();

            String query = "insert into education_details values (edu_id_seq.nextval,?,?,?,?,?,?)";

            PreparedStatement stmt = conObj.prepareStatement(query);
            stmt.setInt(1, user_id);
            stmt.setString(2, clgname);
            stmt.setString(3, university);
            stmt.setDouble(4, percentage);
            stmt.setInt(5, year);
            stmt.setString(6, specialization);


            int count = stmt.executeUpdate();

            conObj.close();

        } catch (Exception e) {
            e.printStackTrace();
        }


    }


    public static void course_insert(String course_name, int duration, String instructor) {

        try {
            Connection conObj = DBConnection.establishConnection();

            String query = "insert into course_details values ( course_id_seq.nextval,?,?,?,?)";

            PreparedStatement stmt = conObj.prepareStatement(query);

            stmt.setInt(1, user_id);
            stmt.setString(2, course_name);
            stmt.setInt(3, duration);
            stmt.setString(4, instructor);


            int count = stmt.executeUpdate();

            conObj.close();
        } catch (Exception e) {
            e.printStackTrace();
        }


    }


}
