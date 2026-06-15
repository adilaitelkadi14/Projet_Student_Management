package com.example.servlet;
import com.example.DAO.StudentDAO;
import com.example.DAO.StudentDAOImpl;
import com.example.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "list":
                List<Student> students = dao.getAllStudents();
                req.setAttribute("students", students);
                req.getRequestDispatcher("/views/list-students.jsp").forward(req, resp);
                break;

            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                Student s = dao.getStudentById(id);
                req.setAttribute("student", s);
                req.getRequestDispatcher("/views/students-form.jsp").forward(req, resp);
                break;

            case "delete":
                int delId = Integer.parseInt(req.getParameter("id"));
                dao.deleteStudent(delId);
                resp.sendRedirect(req.getContextPath() + "/students?action=list");
                break;

            case "new":
                req.getRequestDispatcher("/views/students-form.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        String firstName = req.getParameter("firstName");
        String lastName  = req.getParameter("lastName");
        String email     = req.getParameter("email");
        int age = Integer.parseInt(req.getParameter("age"));

        if ("add".equals(action)) {
            dao.addStudent(new Student(0, firstName, lastName, email, age));
        } else if ("update".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.updateStudent(new Student(id, firstName, lastName, email, age));
        }
        resp.sendRedirect(req.getContextPath() + "/students?action=list");
    }
}
