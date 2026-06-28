package dao;

import java.sql.Connection;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
import util.DBConnection;

public class UserDAO {
    // REGISTER USER
    public boolean registerUser(User user) {
        String sql = "INSERT INTO user_auth"
                + "(NAME, FATHER_NAME, ADDRESS, NATIONAL_ID, GENDER, AGE, NATIONALITY, COURSE, EMAIL, PASSWORD)" +
                "VALUES (?,?,?,?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            String hashed = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt(10));
            ps.setString(1, user.getName());
            ps.setString(2, user.getFather_Name());
            ps.setString(3, user.getAddress());
            ps.setInt(4, user.getNational_ID());
            ps.setString(5, user.getGender());
            ps.setInt(6, user.getAge());
            ps.setString(7, user.getNationality());
            ps.setString(8, user.getCourse());
            ps.setString(9, user.getEmail());
            ps.setString(10, hashed);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;

        }

    }

    // LOGIN USER
    public boolean loginUser(String Email, String Password) {
        String sql = "SELECT PASSWORD FROM user_auth WHERE EMAIL=?";
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, Email.trim());
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("No User found with this E-mail");
                return false;
            }

            String storedHash = rs.getString("PASSWORD");

            if (storedHash == null || storedHash.isEmpty()) {
                System.out.println("Stored Hash is Missing in Database");
                return false;
            }
            if (BCrypt.checkpw(Password, storedHash)) {
                System.out.println("Login Succesfull!");
                return true;
            } else {
                System.out.println("Password Mismatch");
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /*
     * public boolean loginUser(String Email, String Password) {
     * 
     * String sql = "SELECT PASSWORD FROM user_auth WHERE EMAIL=?";
     * try (Connection con = DBConnection.getConnection();
     * PreparedStatement ps = con.prepareStatement(sql)) {
     * ps.setString(1, Email);
     * 
     * 
     * ResultSet rs = ps.executeQuery();
     * if(rs.next()){
     * String storedHash = rs.getString("PASSWORD");
     * if (BCrypt.checkpw(Password, storedHash)){
     * return true;
     * }
     * }
     * 
     * 
     * 
     * } catch (Exception e) {
     * e.printStackTrace();
     * 
     * 
     * }
     * return false;
     * }
     */

    public User getUserByLogin(String Email) {
        String sql = "SELECT NAME, FATHER_NAME, ADDRESS, NATIONAL_ID, GENDER, AGE," +
                "NATIONALITY, COURSE, EMAIL FROM user_auth WHERE EMAIL = ?";
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, Email);
            // ps.setString(2, Password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User();

                user.setName(rs.getString("NAME"));
                user.setFather_Name(rs.getString("FATHER_NAME"));
                user.setAddress(rs.getString("ADDRESS"));
                user.setNational_ID(rs.getInt("NATIONAL_ID"));
                user.setGender(rs.getString("GENDER"));
                user.setAge(rs.getInt("AGE"));

                user.setNationality(rs.getString("NATIONALITY"));
                user.setCourse(rs.getString("COURSE"));
                user.setEmail(rs.getString("EMAIL"));
                // String storedhash = BCrypt.checkpw(Password, storedhash);
                // user.setPassword(rs.getString("PASSWORD"));

                return user;

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;

    }

}