package com.project.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.project.dao.ComplaintDAO;
import com.project.model.Complaints;

@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//here we are getting complaint id 
		String id = req.getParameter("complaint_id");
		//coverts string into int 
		//first it was stored into id then stores in complaint_id has an int
		int complaint_id = Integer.parseInt(id);
		
		ComplaintDAO dao = new ComplaintDAO();
		
		try {
			Complaints cmp = dao.getcomplaintId(complaint_id);
		
			req.setAttribute("complaint", cmp);
			RequestDispatcher rd = req.getRequestDispatcher("view.jsp");
			rd.forward(req, resp);
			//req.getRequestDispatcher("viewcomplaints.jsp").forward(req, resp);
		
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			resp.sendRedirect("techniciandashboard.jsp?page=home");
		}	
	}
}
