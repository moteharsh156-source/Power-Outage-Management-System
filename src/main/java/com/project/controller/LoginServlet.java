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

            User us = dao.Login(email, password);

            if (us != null) {

                HttpSession session = req.getSession();

                // Store logged-in user
                session.setAttribute("us", us);

                // Redirect according to role
                if (us.getRole().equalsIgnoreCase("Citizen")) {

                    resp.sendRedirect("citizendashboard.jsp");

                } 
                else if (us.getRole().equalsIgnoreCase("Technician")) {

                    resp.sendRedirect("techniciandashboard.jsp");

                } 
                else if (us.getRole().equalsIgnoreCase("Admin")) {

                    resp.sendRedirect("admindashboard.jsp");

                } 
                else {

                    session.setAttribute("msg", "Invalid user role");
                    resp.sendRedirect("login.jsp");
                }

            } 
            else {

                HttpSession session = req.getSession();
                session.setAttribute("msg", "Invalid Email or Password");

                resp.sendRedirect("login.jsp");
            }

        } 
        catch (Exception e) {

            e.printStackTrace();

            HttpSession session = req.getSession();
            session.setAttribute("msg",
                    "Something went wrong. Please try again.");

            resp.sendRedirect("login.jsp");
        }
    }
}