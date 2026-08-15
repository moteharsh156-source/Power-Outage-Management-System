package com.project.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.project.dao.ComplaintDAO;
import com.project.model.Complaints;
import com.project.model.User;


@WebServlet("/AssignWorkServlet")
public class AssignWorkServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		HttpSession session = req.getSession();
		
		User us = (User) session.getAttribute("us");
		
		if(us == null) {
			
			resp.sendRedirect("login.jsp");
			return;
		}
		
		int technician_id = us.getUser_id();
		
		ComplaintDAO dao = new ComplaintDAO();
		
		try {
			List<Complaints> list = dao.assignwork(technician_id);
			
			req.setAttribute("assignedComplaints", list);
			
			req.getRequestDispatcher("assignwork.jsp").forward(req, resp);
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			

            resp.sendRedirect("techniciandashboard.jsp?page=home");
			
		}
		
		
		
		
		
	}
}
