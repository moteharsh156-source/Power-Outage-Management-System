package com.project.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.project.dao.ComplaintDAO;
import com.project.model.User;

/**
 * Servlet implementation class UpdateStatusServlet
 */
@WebServlet("/UpdateStatusServlet")
public class UpdateStatusServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	
		HttpSession session = req.getSession();
		
		User us = (User) session.getAttribute("us");
		
		if(us == null) {
			resp.sendRedirect("login.jsp");
		}
		
		int technician_id = us.getUser_id();
		
		int complaint_id = Integer.parseInt(req.getParameter("complaint_id"));
		String status = req.getParameter("status");
		
		ComplaintDAO dao = new ComplaintDAO();
		
		try {
			boolean result = dao.updatestatus(complaint_id, technician_id, status);
		
		    if(result) {
		    	
		    	resp.sendRedirect("AssignWorkServlet");
		    }
		    else {
		    	
		    	resp.sendRedirect("AssignWorkServlet");
		    	
		    	HttpSession se = req.getSession();
		    	se.setAttribute("msg", "Something went wrong");
		    	
		    }
		
		
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}

}
