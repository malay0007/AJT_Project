package com.example.sms.web;

import com.example.sms.dao.StudentDAO;
import com.example.sms.model.Student;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class StudentServlet extends HttpServlet {

    private StudentDAO dao;

    @Override
    public void init() {
        dao = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String path = req.getPathInfo();

        if (path == null || "/".equals(path) || "/list".equals(path)) {

            String q = req.getParameter("q");

            List<Student> students =
                    (q == null || q.isBlank()) ? dao.findAll() : dao.search(q.trim());

            req.setAttribute("students", students);
            req.setAttribute("q", q);

            req.getRequestDispatcher("/WEB-INF/views/list.jsp").forward(req, resp);
            return;
        }

        if ("/new".equals(path)) {
            req.setAttribute("action", "create");
            req.getRequestDispatcher("/WEB-INF/views/form.jsp").forward(req, resp);
            return;
        }

        if ("/edit".equals(path)) {
            int id = Integer.parseInt(req.getParameter("id"));
            req.setAttribute("student", dao.findById(id));
            req.setAttribute("action", "update");
            req.getRequestDispatcher("/WEB-INF/views/form.jsp").forward(req, resp);
            return;
        }

        if ("/delete".equals(path)) {
            dao.delete(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/students/list");
            return;
        }

        resp.sendError(404);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String course = req.getParameter("course");
        LocalDate dob = LocalDate.parse(req.getParameter("dob"));

        if ("create".equals(action)) {
            dao.insert(new Student(name, email, course, dob));
        } else if ("update".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.update(new Student(id, name, email, course, dob));
        }

        resp.sendRedirect(req.getContextPath() + "/students/list");
    }
}
