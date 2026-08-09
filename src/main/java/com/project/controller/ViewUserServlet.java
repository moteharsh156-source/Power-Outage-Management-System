package com.project.controller;

import java.io.IOException;
import java.util.List;

import com.project.dao.UserDAO;
import com.project.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewUserServlet")
public class ViewUserServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			UserDAO dao = new UserDAO();
			List <User> users = dao.getAllUsers();
			req.setAttribute("users", users);
			req.getRequestDispatcher("viewUsers.jsp").forward(req, resp);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}