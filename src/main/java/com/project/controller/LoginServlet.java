package com.project.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.project.dao.UserDAO;
import com.project.model.User;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        UserDAO dao = new UserDAO();

        try {

            User user = dao.Login(email, password);

            if (user != null) {

                HttpSession session = req.getSession();

                // Store complete user object
                session.setAttribute("user", user);

                // Store individual user details
                session.setAttribute("name", user.getFull_name());
                session.setAttribute("email", user.getEmail());
                session.setAttribute("password", user.getPassword());
                session.setAttribute("role", user.getRole());

                // Redirect according to role
                if (user.getRole().equalsIgnoreCase("Citizen")) {

                    resp.sendRedirect("citizenDashboard.jsp");

                } else if (user.getRole().equalsIgnoreCase("Technician")) {

                    resp.sendRedirect("technicianDashboard.jsp");

                } else if (user.getRole().equalsIgnoreCase("Admin")) {

                    resp.sendRedirect("adminDashboard.jsp");

                } else {

                    // Unknown role
                    session.setAttribute("msg", "Invalid user role");
                    resp.sendRedirect("login.jsp");
                }

            } else {

                // Invalid email/password
                HttpSession session = req.getSession();
                session.setAttribute("msg", "Invalid Email or Password");

                resp.sendRedirect("login.jsp");
            }

        } catch (Exception e) {

            e.printStackTrace();

            HttpSession session = req.getSession();
            session.setAttribute("msg", "Something went wrong. Please try again.");

            resp.sendRedirect("login.jsp");
        }
    }
}