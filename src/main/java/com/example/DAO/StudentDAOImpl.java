
package com.example.DAO;

import com.example.DAO.StudentDAO;
import com.example.model.Student;
import java.sql.*;
import java.util.*;

public class StudentDAOImpl implements StudentDAO {


private static final String URL = "jdbc:mysql://host.docker.internal:3306/student_db?useSSL=false&allowPublicKeyRetrieval=true";

private static final String USER = "root";
private static final String PASS = "";  
static {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("✅ Driver MySQL chargé !");
    } catch (ClassNotFoundException e) {
        throw new RuntimeException("❌ Driver MySQL introuvable !", e);
    }
}
    private Connection getConnection() throws SQLException {
        

        return DriverManager.getConnection(URL, USER, PASS);
    }

    @Override
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection con = getConnection();
             Statement st  = con.createStatement();
             ResultSet rs  = st.executeQuery(sql)) {
            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getInt("age")
                );
                list.add(s);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public Student getStudentById(int id) {
        Student s = null;
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                s = new Student(rs.getInt("id"), rs.getString("first_name"),
                    rs.getString("last_name"), rs.getString("email"), rs.getInt("age"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return s;
    }

    @Override
    public void addStudent(Student s) {
        String sql = "INSERT INTO students (first_name, last_name, email, age) VALUES (?,?,?,?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getFirstName());
            ps.setString(2, s.getLastName());
            ps.setString(3, s.getEmail());
            ps.setInt(4, s.getAge());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void updateStudent(Student s) {
        String sql = "UPDATE students SET first_name=?, last_name=?, email=?, age=? WHERE id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getFirstName());
            ps.setString(2, s.getLastName());
            ps.setString(3, s.getEmail());
            ps.setInt(4, s.getAge());
            ps.setInt(5, s.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
